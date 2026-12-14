from .base_repository import BaseRepository
from ..models.servico import Servico


class ServicoRepository(BaseRepository):

    def __init__(self):
        super().__init__(Servico)

    def listar_por_prestador(self, prestador_id: int):
        return self.listar_por_campo("prestador_id", prestador_id)

    def listar_todos(self):
        return self.listar()