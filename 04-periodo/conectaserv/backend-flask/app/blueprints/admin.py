from functools import wraps

from flask import Blueprint, render_template, request, redirect, url_for, flash, session

from ..models.usuario import TipoUsuario
from ..services.admin_service import AdminService
from ..services.usuario_service import UsuarioService

admin_bp = Blueprint("admin", __name__, url_prefix="/admin")


def admin_required(f):
    @wraps(f)
    def decorated(*args, **kwargs):
        if 'usuario_id' not in session:
            flash("Você precisa estar logado para acessar esta página.", "warning")
            return redirect(url_for("auth.login"))
        usuario = UsuarioService().buscar_por_id(session['usuario_id'])
        if usuario is None:
            session.pop('usuario_id', None)
            flash("Sessão inválida. Faça login novamente.", "warning")
            return redirect(url_for("auth.login"))
        if usuario.tipo != TipoUsuario.ADMIN:
            flash("Acesso negado. Esta área é apenas para administradores.", "danger")
            return redirect(url_for("auth.dashboard"))
        return f(*args, **kwargs)
    return decorated


@admin_bp.route("/")
@admin_required
def dashboard():
    contagens = AdminService().contagens()
    return render_template("admin_dashboard.html", **contagens)


@admin_bp.route("/usuarios")
@admin_required
def listar_usuarios():
    usuarios = AdminService().listar_usuarios()
    return render_template(
        "admin_usuarios.html",
        usuarios=usuarios,
        admin_id=session['usuario_id'],
    )


@admin_bp.route("/usuarios/<int:usuario_id>/tipo", methods=["POST"])
@admin_required
def alterar_tipo_usuario(usuario_id):
    novo_tipo = request.form.get("tipo", "")
    try:
        AdminService().alterar_tipo_usuario(session['usuario_id'], usuario_id, novo_tipo)
        flash("Tipo do usuário atualizado com sucesso!", "success")
    except ValueError as erro:
        flash(str(erro), "danger")
    return redirect(url_for("admin.listar_usuarios"))


@admin_bp.route("/usuarios/<int:usuario_id>/excluir", methods=["POST"])
@admin_required
def excluir_usuario(usuario_id):
    try:
        AdminService().excluir_usuario(session['usuario_id'], usuario_id)
        flash("Usuário excluído com sucesso!", "success")
    except ValueError as erro:
        flash(str(erro), "danger")
    return redirect(url_for("admin.listar_usuarios"))


@admin_bp.route("/servicos")
@admin_required
def listar_servicos():
    servicos = AdminService().listar_servicos()
    return render_template("admin_servicos.html", servicos=servicos)


@admin_bp.route("/servicos/<int:servico_id>/excluir", methods=["POST"])
@admin_required
def excluir_servico(servico_id):
    try:
        AdminService().excluir_servico(servico_id)
        flash("Serviço excluído com sucesso!", "success")
    except ValueError as erro:
        flash(str(erro), "danger")
    return redirect(url_for("admin.listar_servicos"))


@admin_bp.route("/contratacoes")
@admin_required
def listar_contratacoes():
    contratacoes = AdminService().listar_contratacoes()
    return render_template("admin_contratacoes.html", contratacoes=contratacoes)


@admin_bp.route("/contratacoes/<int:contratacao_id>/status", methods=["POST"])
@admin_required
def alterar_status_contratacao(contratacao_id):
    novo_status = request.form.get("status", "")
    try:
        AdminService().atualizar_status_contratacao(contratacao_id, novo_status)
        flash(f"Contratação atualizada para: {novo_status.upper()}", "success")
    except ValueError as erro:
        flash(str(erro), "danger")
    return redirect(url_for("admin.listar_contratacoes"))
