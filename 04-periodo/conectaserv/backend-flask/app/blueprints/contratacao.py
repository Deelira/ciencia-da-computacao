from flask import Blueprint, render_template, request, redirect, url_for, flash, session
from datetime import datetime
from ..services.contratacao_service import ContratacaoService
from ..services.servico_service import ServicoService
from ..services.usuario_service import UsuarioService


contratacao_bp = Blueprint("contratacao", __name__, url_prefix="/contratacoes")


@contratacao_bp.route("/agendar/<int:servico_id>", methods=["GET", "POST"])
def agendar(servico_id):
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    usuario = UsuarioService().buscar_por_id(session['usuario_id'])

    if usuario is None:
        session.pop('usuario_id', None)
        flash("Sessão inválida. Faça login novamente.", "warning")
        return redirect(url_for("auth.login"))

    servico = ServicoService().buscar_por_id(servico_id)

    if servico is None:
        flash("Serviço não encontrado.", "danger")
        return redirect(url_for("servico.catalogo"))

    if request.method == "POST":
        data_str = request.form.get("data_agendada")
        hora_str = request.form.get("hora_agendada")

        if not data_str or not hora_str:
            flash("Informe a data e a hora do agendamento.", "danger")
            return render_template("contratacao_agendar.html", servico=servico)

        try:
            data_obj = datetime.strptime(data_str, "%Y-%m-%d").date()
            hora_obj = datetime.strptime(hora_str, "%H:%M").time()
        except (ValueError, TypeError):
            flash("Data ou hora inválida. Verifique os campos e tente novamente.", "danger")
            return render_template("contratacao_agendar.html", servico=servico)

        try:
            ContratacaoService().contratar_servico(usuario, servico_id, data_obj, hora_obj)
        except ValueError as erro:
            flash(str(erro), "danger")
            return render_template("contratacao_agendar.html", servico=servico)

        flash("Serviço agendado com sucesso!", "success")
        return redirect(url_for("contratacao.minhas"))

    return render_template("contratacao_agendar.html", servico=servico)


@contratacao_bp.route("/atualizar-status/<int:contratacao_id>/<string:novo_status>", methods=["POST"])
def atualizar_status(contratacao_id, novo_status):
    if 'usuario_id' not in session:
        flash("Você precisa estar logado.", "warning")
        return redirect(url_for("auth.login"))

    try:
        ContratacaoService().atualizar_status(contratacao_id, session['usuario_id'], novo_status)
        flash(f"Pedido atualizado para: {novo_status.upper()}", "success")
    except ValueError as erro:
        flash(str(erro), "danger")

    if novo_status == 'cancelado':
        return redirect(url_for("contratacao.minhas"))
    else:
        return redirect(url_for("contratacao.recebidas"))


@contratacao_bp.route("/minhas")
def minhas():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    contratacoes = ContratacaoService().listar_minhas_contratacoes(session['usuario_id'])
    return render_template(
        "contratacao_listar.html",
        contratacoes=contratacoes,
        is_cliente=True
    )


@contratacao_bp.route("/recebidas")
def recebidas():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    contratacoes = ContratacaoService().listar_pedidos_recebidos(session['usuario_id'])
    return render_template(
        "contratacao_listar.html",
        contratacoes=contratacoes,
        is_cliente=False
    )
