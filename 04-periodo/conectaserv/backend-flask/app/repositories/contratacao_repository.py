from ..extensions import db
from ..models.contratacao import Contratacao
from ..models.servico import Servico

class ContratacaoRepository:
    def __init__(self):
        self.model = Contratacao

    def criar(self, cliente_id, servico_id, status, data_agendada, hora_agendada):
        contratacao = Contratacao(
            cliente_id=cliente_id,
            servico_id=servico_id,
            status=status,
            data_agendada=data_agendada,
            hora_agendada=hora_agendada
        )
        db.session.add(contratacao)
        db.session.commit()
        return contratacao

    def buscar_por_id(self, id):
        return db.session.get(Contratacao, id)

    def atualizar(self, contratacao, dados):
        for campo, valor in dados.items():
            setattr(contratacao, campo, valor)
        db.session.commit()
        return contratacao

    def listar_todas(self):
        return Contratacao.query.all()

    def deletar(self, contratacao):
        db.session.delete(contratacao)
        db.session.commit()

    def listar_por_cliente(self, cliente_id):
        return Contratacao.query.filter_by(cliente_id=cliente_id).all()

    def listar_por_prestador(self, prestador_id):
        return db.session.query(Contratacao).join(Servico).filter(Servico.prestador_id == prestador_id).all()

    def buscar_conflito(self, prestador_id, data_agendada, hora_agendada):
        return (
            db.session.query(Contratacao)
            .join(Servico)
            .filter(
                Servico.prestador_id == prestador_id,
                Contratacao.data_agendada == data_agendada,
                Contratacao.hora_agendada == hora_agendada,
                Contratacao.status.in_(["pendente", "aceito"]),
            )
            .first()
        )