from ..extensions import db
from ..models.usuario import TipoUsuario
from ..repositories.usuario_repository import UsuarioRepository
from ..repositories.servico_repository import ServicoRepository
from ..repositories.contratacao_repository import ContratacaoRepository

TRANSICOES_ADMIN = {
    "pendente": {"aceito", "recusado", "cancelado"},
    "aceito": {"concluido", "cancelado"},
    "recusado": set(),
    "concluido": set(),
    "cancelado": set(),
}

TIPOS_VALIDOS = {
    "cliente": TipoUsuario.CLIENTE,
    "prestador": TipoUsuario.PRESTADOR,
    "admin": TipoUsuario.ADMIN,
}


class AdminService:

    def __init__(self):
        self.usuarios = UsuarioRepository()
        self.servicos = ServicoRepository()
        self.contratacoes = ContratacaoRepository()

    def contagens(self):
        return {
            "total_usuarios": len(self.usuarios.listar()),
            "total_servicos": len(self.servicos.listar()),
            "total_contratacoes": len(self.contratacoes.listar_todas()),
            "total_admins": len(self.usuarios.listar_por_tipo(TipoUsuario.ADMIN)),
        }

    def listar_usuarios(self):
        return self.usuarios.listar()

    def listar_servicos(self):
        return self.servicos.listar()

    def listar_contratacoes(self):
        return self.contratacoes.listar_todas()

    def _eh_ultimo_admin(self, usuario):
        if usuario.tipo != TipoUsuario.ADMIN:
            return False
        return len(self.usuarios.listar_por_tipo(TipoUsuario.ADMIN)) <= 1

    def alterar_tipo_usuario(self, admin_id, usuario_id, novo_tipo_str):
        if admin_id == usuario_id:
            raise ValueError("Você não pode alterar o seu próprio tipo.")
        if novo_tipo_str not in TIPOS_VALIDOS:
            raise ValueError("Tipo de usuário inválido.")
        usuario = self.usuarios.buscar_por_id(usuario_id)
        if not usuario:
            raise ValueError("Usuário não encontrado.")
        novo_tipo = TIPOS_VALIDOS[novo_tipo_str]
        if usuario.tipo == TipoUsuario.ADMIN and novo_tipo != TipoUsuario.ADMIN:
            if self._eh_ultimo_admin(usuario):
                raise ValueError("Não é possível rebaixar o último administrador.")
        self.usuarios.atualizar(usuario, {"tipo": novo_tipo})
        return usuario

    def excluir_usuario(self, admin_id, usuario_id):
        if admin_id == usuario_id:
            raise ValueError("Você não pode excluir a sua própria conta.")
        usuario = self.usuarios.buscar_por_id(usuario_id)
        if not usuario:
            raise ValueError("Usuário não encontrado.")
        if self._eh_ultimo_admin(usuario):
            raise ValueError("Não é possível excluir o último administrador.")
        for contratacao in self.contratacoes.listar_por_cliente(usuario.id):
            self.contratacoes.deletar(contratacao)
        for servico in self.servicos.listar_por_prestador(usuario.id):
            for contratacao in self.contratacoes.listar_todas():
                if contratacao.servico_id == servico.id:
                    self.contratacoes.deletar(contratacao)
            self.servicos.deletar(servico)
        self.usuarios.deletar(usuario)
        return usuario

    def excluir_servico(self, servico_id):
        servico = self.servicos.buscar_por_id(servico_id)
        if not servico:
            raise ValueError("Serviço não encontrado.")
        for contratacao in self.contratacoes.listar_todas():
            if contratacao.servico_id == servico.id:
                self.contratacoes.deletar(contratacao)
        self.servicos.deletar(servico)
        return servico

    def atualizar_status_contratacao(self, contratacao_id, novo_status):
        contratacao = self.contratacoes.buscar_por_id(contratacao_id)
        if not contratacao:
            raise ValueError("Contratação não encontrada.")
        permitidos = TRANSICOES_ADMIN.get(contratacao.status, set())
        if novo_status not in permitidos:
            raise ValueError(
                f"Não é possível mudar o status de '{contratacao.status}' "
                f"para '{novo_status}'."
            )
        self.contratacoes.atualizar(contratacao, {"status": novo_status})
        return contratacao
