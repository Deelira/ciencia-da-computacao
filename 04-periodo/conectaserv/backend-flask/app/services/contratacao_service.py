from datetime import datetime

from ..repositories.contratacao_repository import ContratacaoRepository
from ..models.contratacao import Contratacao
from ..models.usuario import TipoUsuario


class ContratacaoService:
    def __init__(self):
        self.repo = ContratacaoRepository()

    def contratar_servico(self, usuario_logado, servico_id, data_agendada, hora_agendada):
        if usuario_logado.tipo not in [TipoUsuario.CLIENTE, TipoUsuario.PRESTADOR]:
            raise ValueError("Apenas clientes e prestadores podem contratar serviços.")

        from ..repositories.servico_repository import ServicoRepository
        servico = ServicoRepository().buscar_por_id(servico_id)

        if not servico:
            raise ValueError("Serviço não encontrado.")

        if servico.prestador_id == usuario_logado.id:
            raise ValueError("Você não pode contratar o seu próprio serviço.")

        if data_agendada is None or hora_agendada is None:
            raise ValueError("Informe a data e a hora do agendamento.")

        agendado = datetime.combine(data_agendada, hora_agendada)
        if agendado < datetime.now():
            raise ValueError(
                "Não é possível agendar para uma data ou hora no passado. "
                "Escolha uma data e hora futuras."
            )

        conflito = self.repo.buscar_conflito(
            servico.prestador_id, data_agendada, hora_agendada
        )
        if conflito is not None:
            raise ValueError(
                "O prestador já tem um compromisso nesse dia e horário. "
                "Escolha outra data ou hora."
            )

        return self.repo.criar(
            cliente_id=usuario_logado.id,
            servico_id=servico_id,
            status="pendente",
            data_agendada=data_agendada,
            hora_agendada=hora_agendada
        )

    def atualizar_status(self, contratacao_id, usuario_id, novo_status):
        contratacao = self.repo.buscar_por_id(contratacao_id)

        if not contratacao:
            raise ValueError("Contratação não encontrada.")

        if novo_status == 'cancelado':
            if contratacao.cliente_id != usuario_id:
                raise ValueError("Apenas o cliente que fez o pedido pode cancelá-lo.")
            if contratacao.status != 'pendente':
                raise ValueError("Este pedido já foi aceito ou finalizado e não pode mais ser cancelado.")

        elif novo_status in ['aceito', 'recusado', 'concluido']:
            if contratacao.servico.prestador_id != usuario_id:
                raise ValueError("Apenas o prestador do serviço pode alterar este pedido.")

            if novo_status in ['aceito', 'recusado'] and contratacao.status != 'pendente':
                raise ValueError("Apenas pedidos pendentes podem ser aceitos ou recusados.")
            if novo_status == 'concluido' and contratacao.status != 'aceito':
                raise ValueError("Apenas pedidos aceitos podem ser concluídos.")
        else:
            raise ValueError("Ação inválida.")

        self.repo.atualizar(contratacao, {"status": novo_status})

    def listar_minhas_contratacoes(self, cliente_id):
        return self.repo.listar_por_cliente(cliente_id)

    def listar_pedidos_recebidos(self, prestador_id):
        return self.repo.listar_por_prestador(prestador_id)