from ..models.usuario import Usuario, TipoUsuario
from ..repositories.usuario_repository import UsuarioRepository
from flask import session


class UsuarioService:

    def __init__(self):
        self.repo = UsuarioRepository()

    def criar_usuario(self, nome: str, email: str, senha: str, tipo: TipoUsuario = TipoUsuario.CLIENTE) -> Usuario:
        if not nome or not nome.strip():
            raise ValueError("O nome é obrigatório.")
        if not email or "@" not in email:
            raise ValueError("Informe um e-mail válido.")
        if not senha or len(senha) < 6:
            raise ValueError("A senha deve ter pelo menos 6 caracteres.")

        email = email.strip().lower()

        if self.repo.buscar_por_email(email):
            raise ValueError("Já existe um usuário cadastrado com esse e-mail.")

        usuario = Usuario(nome=nome.strip(), email=email, tipo=tipo)
        usuario.set_senha(senha)

        return self.repo.criar(
            nome=usuario.nome,
            email=usuario.email,
            senha_hash=usuario.senha_hash,
            tipo=usuario.tipo,
        )

    def buscar_por_id(self, id: int):
        return self.repo.buscar_por_id(id)

    def buscar_por_email(self, email: str):
        return self.repo.buscar_por_email(email.strip().lower())

    def listar_usuarios(self):
        return self.repo.listar()

    def autenticar(self, email: str, senha: str):
        if not email or not senha:
            return None

        usuario = self.repo.buscar_por_email(email.strip().lower())
        if not usuario:
            return None

        if not usuario.checar_senha(senha):
            return None

        return usuario

    def tornar_prestador(self, usuario_id: int):
        usuario = self.repo.buscar_por_id(usuario_id)
        if not usuario:
            raise ValueError("Usuário não encontrado.")

        if usuario.tipo == TipoUsuario.PRESTADOR:
            raise ValueError("Você já é um prestador.")

        self.repo.atualizar(usuario, {"tipo": TipoUsuario.PRESTADOR})
        return usuario

    def usuario_logado(self):
        usuario_id = session.get('usuario_id')
        if usuario_id is None:
            return None
        return self.buscar_por_id(usuario_id)