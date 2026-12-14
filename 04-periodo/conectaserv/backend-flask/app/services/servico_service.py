from ..repositories.contratacao_repository import ContratacaoRepository
from ..repositories.servico_repository import ServicoRepository
from ..models.servico import Servico


class ServicoService:

    def __init__(self):
        self.repo = ServicoRepository()
        self.contratacoes = ContratacaoRepository()

    def _validar_servico(self, titulo: str, descricao: str, preco: str):
        if not isinstance(titulo, str) or not titulo.strip():
            raise ValueError("O título do serviço é obrigatório.")
        if not isinstance(descricao, str) or not descricao.strip():
            raise ValueError("A descrição do serviço é obrigatória.")

        try:
            preco_float = float(preco)
        except (ValueError, TypeError):
            raise ValueError("O preço deve ser um número válido.")

        if preco_float <= 0:
            raise ValueError("O preço deve ser maior que zero.")

        return titulo.strip(), descricao.strip(), preco_float

    def _buscar_do_prestador(self, prestador_id: int, servico_id: int) -> Servico:
        servico = self.repo.buscar_por_id(servico_id)
        if servico is None:
            raise LookupError("Serviço não encontrado.")
        if servico.prestador_id != prestador_id:
            raise PermissionError("Você só pode alterar os seus próprios serviços.")
        return servico

    def criar_servico(self, prestador_id: int, titulo: str, descricao: str, preco: str) -> Servico:
        titulo, descricao, preco_float = self._validar_servico(titulo, descricao, preco)

        return self.repo.criar(
            prestador_id=prestador_id,
            titulo=titulo,
            descricao=descricao,
            preco=preco_float
        )

    def atualizar_servico(self, prestador_id: int, servico_id: int, titulo: str, descricao: str, preco: str) -> Servico:
        servico = self._buscar_do_prestador(prestador_id, servico_id)
        titulo, descricao, preco_float = self._validar_servico(titulo, descricao, preco)

        return self.repo.atualizar(servico, {
            "titulo": titulo,
            "descricao": descricao,
            "preco": preco_float,
        })

    def excluir_servico(self, prestador_id: int, servico_id: int) -> Servico:
        servico = self._buscar_do_prestador(prestador_id, servico_id)

        for contratacao in self.contratacoes.listar_todas():
            if contratacao.servico_id == servico.id:
                self.contratacoes.deletar(contratacao)
        self.repo.deletar(servico)
        return servico

    def listar_servicos_do_prestador(self, prestador_id: int):
        return self.repo.listar_por_prestador(prestador_id)

    def listar_catalogo(self):
        return self.repo.listar_todos()

    def buscar_por_id(self, servico_id: int):
        return self.repo.buscar_por_id(servico_id)
