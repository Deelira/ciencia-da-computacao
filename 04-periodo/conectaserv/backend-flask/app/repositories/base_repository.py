from ..extensions import db


class BaseRepository:

    def __init__(self, model):
        self.model = model

    def criar(self, **kwargs):
        obj = self.model(**kwargs)
        db.session.add(obj)
        db.session.commit()
        return obj

    def buscar_por_id(self, id):
        return db.session.get(self.model, id)

    def listar(self):
        return self.model.query.all()

    def buscar_por_campo(self, campo: str, valor):
        return self.model.query.filter_by(**{campo: valor}).first()

    def listar_por_campo(self, campo: str, valor):
        return self.model.query.filter_by(**{campo: valor}).all()

    def atualizar(self, obj, dados: dict):
        for campo, valor in dados.items():
            setattr(obj, campo, valor)
        db.session.commit()
        return obj

    def deletar(self, obj):
        db.session.delete(obj)
        db.session.commit()