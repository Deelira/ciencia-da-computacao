import argparse
import getpass
import sys

from app import create_app
from app.extensions import db
from app.models.usuario import TipoUsuario
from app.services.usuario_service import UsuarioService


def main():
    parser = argparse.ArgumentParser(description="Criar ou promover um administrador do ConectaServ.")
    parser.add_argument("--email", required=True, help="E-mail do administrador.")
    parser.add_argument("--senha", help="Senha do administrador (se omitida, será pedida).")
    parser.add_argument("--nome", default="Administrador", help="Nome (usado só ao criar um usuário novo).")
    args = parser.parse_args()

    senha = args.senha or getpass.getpass("Senha do administrador: ")
    if len(senha) < 6:
        print("Erro: a senha deve ter pelo menos 6 caracteres.", file=sys.stderr)
        return 1

    app = create_app()
    with app.app_context():
        service = UsuarioService()
        existente = service.buscar_por_email(args.email)
        if existente:
            if existente.tipo == TipoUsuario.ADMIN:
                print(f"O usuário {existente.email} já é administrador.")
            else:
                existente.tipo = TipoUsuario.ADMIN
                db.session.commit()
                print(f"Usuário {existente.email} promovido a administrador.")
        else:
            service.criar_usuario(args.nome, args.email, senha, TipoUsuario.ADMIN)
            print(f"Administrador {args.email} criado com sucesso.")
        print("Acesse a área do admin em /admin após fazer login com esse e-mail.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
