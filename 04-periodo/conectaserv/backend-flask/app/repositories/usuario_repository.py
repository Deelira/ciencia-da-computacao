from .base_repository import BaseRepository
from ..models.usuario import Usuario


class UsuarioRepository(BaseRepository):

    def __init__(self):
        super().__init__(Usuario)

    def buscar_por_email(self, email: str):
        return self.buscar_por_campo("email", email)

    def listar_por_tipo(self, tipo):
        return self.listar_por_campo("tipo", tipo)