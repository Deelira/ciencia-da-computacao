from datetime import datetime
from functools import wraps

from flask import Blueprint, jsonify, request, session

from ..models.usuario import TipoUsuario
from ..repositories.contratacao_repository import ContratacaoRepository
from ..services.admin_service import AdminService
from ..services.contratacao_service import ContratacaoService
from ..services.servico_service import ServicoService
from ..services.usuario_service import UsuarioService

api_bp = Blueprint("api", __name__, url_prefix="/api")

STATUS_VALIDOS = {"pendente", "aceito", "recusado", "concluido", "cancelado"}


def usuario_json(usuario):
    return {
        "id": usuario.id,
        "nome": usuario.nome,
        "email": usuario.email,
        "tipo": usuario.tipo.value,
    }


def servico_json(servico):
    prestador_nome = ""
    if servico.prestador is not None:
        prestador_nome = servico.prestador.nome or ""
    return {
        "id": servico.id,
        "titulo": servico.titulo,
        "descricao": servico.descricao,
        "preco": float(servico.preco),
        "prestador_id": servico.prestador_id,
        "prestador_nome": prestador_nome,
    }


def contratacao_json(contratacao):
    servico = contratacao.servico
    prestador_nome = ""
    if servico is not None and servico.prestador is not None:
        prestador_nome = servico.prestador.nome or ""
    return {
        "id": contratacao.id,
        "status": contratacao.status,
        "data_agendada": contratacao.data_agendada.isoformat()
        if contratacao.data_agendada
        else None,
        "hora_agendada": contratacao.hora_agendada.strftime("%H:%M")
        if contratacao.hora_agendada
        else None,
        "cliente_id": contratacao.cliente_id,
        "servico_id": contratacao.servico_id,
        "servico": {
            "titulo": servico.titulo if servico is not None else "",
            "preco": float(servico.preco) if servico is not None else 0.0,
            "prestador_nome": prestador_nome,
        },
    }


def contratacao_admin_json(contratacao):
    dados = contratacao_json(contratacao)
    cliente = contratacao.cliente
    servico = contratacao.servico
    dados["cliente_nome"] = cliente.nome if cliente is not None else ""
    dados["servico_titulo"] = servico.titulo if servico is not None else ""
    return dados


def erro(mensagem, status):
    return jsonify({"erro": mensagem}), status


def corpo_json():
    dados = request.get_json(silent=True)
    return dados if isinstance(dados, dict) else {}


def usuario_logado():
    usuario_id = session.get("usuario_id")
    if usuario_id is None:
        return None
    usuario = UsuarioService().buscar_por_id(usuario_id)
    if usuario is None:
        session.pop("usuario_id", None)
    return usuario


def login_obrigatorio(f):
    @wraps(f)
    def decorada(*args, **kwargs):
        usuario = usuario_logado()
        if usuario is None:
            return erro("Você precisa estar logado para acessar esta página.", 401)
        return f(usuario, *args, **kwargs)

    return decorada


def prestador_obrigatorio(f):
    @wraps(f)
    def decorada(usuario, *args, **kwargs):
        if usuario.tipo != TipoUsuario.PRESTADOR:
            return erro("Apenas prestadores podem realizar esta ação.", 403)
        return f(usuario, *args, **kwargs)

    return decorada


def admin_obrigatorio(f):
    @wraps(f)
    def decorada(usuario, *args, **kwargs):
        if usuario.tipo != TipoUsuario.ADMIN:
            return erro("Apenas administradores podem realizar esta ação.", 403)
        return f(usuario, *args, **kwargs)

    return decorada


@api_bp.route("/auth/register", methods=["POST"])
def api_register():
    dados = corpo_json()
    tipo_str = (dados.get("tipo") or "cliente").strip().lower()
    if tipo_str == "cliente":
        tipo = TipoUsuario.CLIENTE
    elif tipo_str == "prestador":
        tipo = TipoUsuario.PRESTADOR
    else:
        return erro("Tipo de usuário inválido. Use 'cliente' ou 'prestador'.", 400)
    try:
        usuario = UsuarioService().criar_usuario(
            dados.get("nome", ""),
            dados.get("email", ""),
            dados.get("senha", ""),
            tipo,
        )
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify(usuario_json(usuario)), 201


@api_bp.route("/auth/login", methods=["POST"])
def api_login():
    dados = corpo_json()
    usuario = UsuarioService().autenticar(
        dados.get("email", ""), dados.get("senha", "")
    )
    if not usuario:
        return erro("E-mail ou senha inválidos.", 401)
    session["usuario_id"] = usuario.id
    return jsonify(usuario_json(usuario)), 200


@api_bp.route("/auth/logout", methods=["POST"])
def api_logout():
    session.pop("usuario_id", None)
    return jsonify({}), 200


@api_bp.route("/auth/me", methods=["GET"])
@login_obrigatorio
def api_me(usuario):
    return jsonify(usuario_json(usuario)), 200


@api_bp.route("/auth/tornar-prestador", methods=["POST"])
@login_obrigatorio
def api_tornar_prestador(usuario):
    if usuario.tipo == TipoUsuario.PRESTADOR:
        return erro("Você já é um prestador.", 400)
    if usuario.tipo == TipoUsuario.ADMIN:
        return erro("Administradores não podem se tornar prestadores.", 400)
    try:
        usuario = UsuarioService().tornar_prestador(usuario.id)
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify(usuario_json(usuario)), 200


@api_bp.route("/servicos/catalogo", methods=["GET"])
@login_obrigatorio
def api_catalogo(usuario):
    servicos = ServicoService().listar_catalogo()
    return jsonify([servico_json(s) for s in servicos]), 200


@api_bp.route("/servicos/meus", methods=["GET"])
@login_obrigatorio
@prestador_obrigatorio
def api_meus_servicos(usuario):
    servicos = ServicoService().listar_servicos_do_prestador(usuario.id)
    return jsonify([servico_json(s) for s in servicos]), 200


@api_bp.route("/servicos/<int:servico_id>", methods=["GET"])
@login_obrigatorio
def api_servico_por_id(usuario, servico_id):
    servico = ServicoService().buscar_por_id(servico_id)
    if servico is None:
        return erro("Serviço não encontrado.", 404)
    return jsonify(servico_json(servico)), 200


@api_bp.route("/servicos", methods=["POST"])
@login_obrigatorio
@prestador_obrigatorio
def api_criar_servico(usuario):
    dados = corpo_json()
    try:
        servico = ServicoService().criar_servico(
            usuario.id,
            dados.get("titulo", ""),
            dados.get("descricao", ""),
            dados.get("preco"),
        )
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify(servico_json(servico)), 201


@api_bp.route("/servicos/<int:servico_id>", methods=["PATCH"])
@login_obrigatorio
@prestador_obrigatorio
def api_atualizar_servico(usuario, servico_id):
    dados = corpo_json()
    try:
        servico = ServicoService().atualizar_servico(
            usuario.id,
            servico_id,
            dados.get("titulo", ""),
            dados.get("descricao", ""),
            dados.get("preco"),
        )
    except LookupError as exc:
        return erro(str(exc), 404)
    except PermissionError as exc:
        return erro(str(exc), 403)
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify(servico_json(servico)), 200


@api_bp.route("/servicos/<int:servico_id>", methods=["DELETE"])
@login_obrigatorio
@prestador_obrigatorio
def api_excluir_servico(usuario, servico_id):
    try:
        ServicoService().excluir_servico(usuario.id, servico_id)
    except LookupError as exc:
        return erro(str(exc), 404)
    except PermissionError as exc:
        return erro(str(exc), 403)
    return jsonify({"ok": True}), 200


@api_bp.route("/contratacoes", methods=["POST"])
@login_obrigatorio
def api_criar_contratacao(usuario):
    dados = corpo_json()
    servico_id = dados.get("servico_id")
    data_str = dados.get("data_agendada")
    hora_str = dados.get("hora_agendada")
    if servico_id is None:
        return erro("Informe o serviço a ser contratado.", 400)
    if not data_str or not hora_str:
        return erro("Informe a data e a hora do agendamento.", 400)
    try:
        data_obj = datetime.strptime(str(data_str), "%Y-%m-%d").date()
        hora_obj = datetime.strptime(str(hora_str), "%H:%M").time()
    except (ValueError, TypeError):
        return erro("Data ou hora inválida. Verifique os campos e tente novamente.", 400)
    try:
        contratacao = ContratacaoService().contratar_servico(
            usuario, servico_id, data_obj, hora_obj
        )
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify(contratacao_json(contratacao)), 201


@api_bp.route("/contratacoes/minhas", methods=["GET"])
@login_obrigatorio
def api_minhas_contratacoes(usuario):
    contratacoes = ContratacaoService().listar_minhas_contratacoes(usuario.id)
    return jsonify([contratacao_json(c) for c in contratacoes]), 200


@api_bp.route("/contratacoes/recebidas", methods=["GET"])
@login_obrigatorio
@prestador_obrigatorio
def api_contratacoes_recebidas(usuario):
    contratacoes = ContratacaoService().listar_pedidos_recebidos(usuario.id)
    return jsonify([contratacao_json(c) for c in contratacoes]), 200


@api_bp.route("/contratacoes/<int:contratacao_id>", methods=["PATCH"])
@login_obrigatorio
def api_atualizar_contratacao(usuario, contratacao_id):
    dados = corpo_json()
    novo_status = dados.get("status")
    if not novo_status or novo_status not in STATUS_VALIDOS:
        return erro("Status inválido.", 400)
    if ContratacaoRepository().buscar_por_id(contratacao_id) is None:
        return erro("Contratação não encontrada.", 404)
    try:
        ContratacaoService().atualizar_status(
            contratacao_id, usuario.id, novo_status
        )
    except ValueError as exc:
        mensagem = str(exc)
        if mensagem.startswith("Apenas o cliente") or mensagem.startswith(
            "Apenas o prestador"
        ):
            return erro(mensagem, 403)
        return erro(mensagem, 400)
    contratacao = ContratacaoRepository().buscar_por_id(contratacao_id)
    return jsonify(contratacao_json(contratacao)), 200


@api_bp.route("/admin/", methods=["GET"])
@api_bp.route("/admin", methods=["GET"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_dashboard(usuario):
    return jsonify(AdminService().contagens()), 200


@api_bp.route("/admin/usuarios", methods=["GET"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_usuarios(usuario):
    usuarios = AdminService().listar_usuarios()
    return jsonify([usuario_json(u) for u in usuarios]), 200


@api_bp.route("/admin/usuarios/<int:usuario_id>/tipo", methods=["PATCH"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_alterar_tipo(usuario, usuario_id):
    dados = corpo_json()
    tipo_str = str(dados.get("tipo") or "").strip().lower()
    if tipo_str not in {"cliente", "prestador", "admin"}:
        return erro("Tipo de usuário inválido. Use 'cliente', 'prestador' ou 'admin'.", 400)
    if UsuarioService().buscar_por_id(usuario_id) is None:
        return erro("Usuário não encontrado.", 404)
    try:
        alterado = AdminService().alterar_tipo_usuario(usuario.id, usuario_id, tipo_str)
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify(usuario_json(alterado)), 200


@api_bp.route("/admin/usuarios/<int:usuario_id>", methods=["DELETE"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_excluir_usuario(usuario, usuario_id):
    if UsuarioService().buscar_por_id(usuario_id) is None:
        return erro("Usuário não encontrado.", 404)
    try:
        AdminService().excluir_usuario(usuario.id, usuario_id)
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify({"ok": True}), 200


@api_bp.route("/admin/servicos", methods=["GET"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_servicos(usuario):
    servicos = AdminService().listar_servicos()
    return jsonify([servico_json(s) for s in servicos]), 200


@api_bp.route("/admin/servicos/<int:servico_id>", methods=["DELETE"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_excluir_servico(usuario, servico_id):
    if ServicoService().buscar_por_id(servico_id) is None:
        return erro("Serviço não encontrado.", 404)
    try:
        AdminService().excluir_servico(servico_id)
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify({"ok": True}), 200


@api_bp.route("/admin/contratacoes", methods=["GET"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_contratacoes(usuario):
    contratacoes = AdminService().listar_contratacoes()
    return jsonify([contratacao_admin_json(c) for c in contratacoes]), 200


@api_bp.route("/admin/contratacoes/<int:contratacao_id>/status", methods=["PATCH"])
@login_obrigatorio
@admin_obrigatorio
def api_admin_alterar_status(usuario, contratacao_id):
    dados = corpo_json()
    novo_status = dados.get("status")
    if not novo_status or novo_status not in {"aceito", "recusado", "cancelado", "concluido"}:
        return erro("Status inválido.", 400)
    if ContratacaoRepository().buscar_por_id(contratacao_id) is None:
        return erro("Contratação não encontrada.", 404)
    try:
        contratacao = AdminService().atualizar_status_contratacao(contratacao_id, novo_status)
    except ValueError as exc:
        return erro(str(exc), 400)
    return jsonify(contratacao_admin_json(contratacao)), 200
