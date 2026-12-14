from flask import Blueprint, render_template, request, redirect, url_for, flash, session
from ..services.servico_service import ServicoService
from ..services.usuario_service import UsuarioService
from ..models.usuario import TipoUsuario


servico_bp = Blueprint("servico", __name__, url_prefix="/servicos")


@servico_bp.route("/cadastrar", methods=["GET", "POST"])
def cadastrar():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    usuario = UsuarioService().buscar_por_id(session['usuario_id'])

    if usuario is None:
        session.pop('usuario_id', None)
        flash("Sessão inválida. Faça login novamente.", "warning")
        return redirect(url_for("auth.login"))

    if usuario.tipo != TipoUsuario.PRESTADOR:
        flash("Apenas prestadores podem cadastrar serviços.", "warning")
        return redirect(url_for("auth.dashboard"))

    if request.method == "POST":
        titulo = request.form.get("titulo", "")
        descricao = request.form.get("descricao", "")
        preco = request.form.get("preco", "")

        try:
            ServicoService().criar_servico(usuario.id, titulo, descricao, preco)
            flash("Serviço cadastrado com sucesso!", "success")
            return redirect(url_for("servico.meus_servicos"))
        except ValueError as erro:
            flash(str(erro), "danger")

    return render_template("servico_cadastrar.html")


@servico_bp.route("/meus-servicos")
def meus_servicos():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    servicos = ServicoService().listar_servicos_do_prestador(session['usuario_id'])
    return render_template(
        "servico_listar.html",
        servicos=servicos,
        is_meus_servicos=True
    )


@servico_bp.route("/catalogo")
def catalogo():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    servicos = ServicoService().listar_catalogo()
    return render_template(
        "servico_listar.html",
        servicos=servicos,
        is_meus_servicos=False
    )