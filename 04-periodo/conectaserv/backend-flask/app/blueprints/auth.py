from flask import Blueprint, render_template, request, redirect, url_for, flash, session
from ..services.usuario_service import UsuarioService
from ..models.usuario import TipoUsuario


auth_bp = Blueprint("auth", __name__)


@auth_bp.route("/")
def index():
    return redirect(url_for("auth.dashboard"))


@auth_bp.route("/login", methods=["GET", "POST"])
def login():
    if 'usuario_id' in session:
        return redirect(url_for("auth.dashboard"))
    
    if request.method == "POST":
        email = request.form.get("email", "").strip()
        senha = request.form.get("senha", "")
        usuario = UsuarioService().autenticar(email, senha)
        
        if usuario:
            session['usuario_id'] = usuario.id
            flash("Login realizado com sucesso!", "success")
            return redirect(url_for("auth.dashboard"))
            
        flash("E-mail ou senha inválidos.", "danger")
        
    return render_template("login.html")


@auth_bp.route("/register", methods=["GET", "POST"])
def register():
    if 'usuario_id' in session:
        return redirect(url_for("auth.dashboard"))

    if request.method == "POST":
        nome = request.form.get("nome", "")
        email = request.form.get("email", "")
        senha = request.form.get("senha", "")
        tipo_form = request.form.get("tipo", "cliente")

        if tipo_form == "prestador":
            tipo_enum = TipoUsuario.PRESTADOR
        else:
            tipo_enum = TipoUsuario.CLIENTE

        try:
            UsuarioService().criar_usuario(nome, email, senha, tipo_enum)
            flash("Conta criada com sucesso! Faça login.", "success")
            return redirect(url_for("auth.login"))
        except ValueError as erro:
            flash(str(erro), "danger")

    return render_template("register.html")


@auth_bp.route("/logout")
def logout():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    session.pop('usuario_id', None)
    flash("Você saiu da sua conta.", "info")
    return redirect(url_for("auth.login"))


@auth_bp.route("/tornar-prestador", methods=["POST"])
def tornar_prestador():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    try:
        UsuarioService().tornar_prestador(session['usuario_id'])
        flash("Parabéns! Sua conta foi atualizada. Agora você também pode oferecer serviços.", "success")
    except ValueError as erro:
        flash(str(erro), "danger")

    return redirect(url_for("auth.dashboard"))


@auth_bp.route("/dashboard")
def dashboard():
    if 'usuario_id' not in session:
        flash("Você precisa estar logado para acessar esta página.", "warning")
        return redirect(url_for("auth.login"))

    usuario = UsuarioService().buscar_por_id(session['usuario_id'])

    if usuario is None:
        session.pop('usuario_id', None)
        flash("Sessão inválida. Faça login novamente.", "warning")
        return redirect(url_for("auth.login"))

    return render_template("dashboard.html", usuario=usuario)