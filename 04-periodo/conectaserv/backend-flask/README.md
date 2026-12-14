# ConectaServ — Back-end

Marketplace de serviços em Flask (projeto de faculdade, banco de dados local).

- **Cliente** contrata serviços do catálogo e acompanha os pedidos.
- **Prestador** cadastra serviços e aceita, recusa ou conclui os pedidos recebidos.
- **Super Usuário (Administrador)** gerencia todo o sistema: usuários, serviços e contratações.

## Stack

- Flask 3, Flask-SQLAlchemy, PostgreSQL (`psycopg2-binary`)
- Autenticação por sessão Flask + hash de senha (Werkzeug)
- Templates Jinja2 + Bootstrap

## Como rodar localmente

```bash
python -m venv venv
# Windows: venv\Scripts\activate
# Linux/macOS: source venv/bin/activate
pip install -r requirements.txt
```

Suba o PostgreSQL local e crie o banco e o usuário configurados em
`app/config.py` (banco `conectaserv`, na porta 5432). As tabelas são
criadas automaticamente ao iniciar a aplicação.

```bash
python run.py
```

Acesse `http://127.0.0.1:5000` — a rota `/` redireciona para o painel
(ou para o login, se não houver sessão).

## API JSON para o front-end (base `/api`)

O front-end React + Vite (`AvaFinalJoaoNicolas`) consome o back pela
API JSON em `http://localhost:5000/api`, com autenticação por sessão
(cookie) e CORS com credenciais liberado apenas para
`http://localhost:5173` e `http://127.0.0.1:5173`. O contrato completo
está em `API_CONTRACT.md` no repositório do front.

Para rodar os dois juntos:

```bash
# Terminal 1 — back (porta 5000)
python run.py

# Terminal 2 — front (porta 5173)
cd ../AvaFinalJoaoNicolas
npm install
npm run dev
```

Endpoints (todos retornam JSON; erros sempre `{"erro": "mensagem"}`):

| Método | Rota | Quem pode |
|--------|------|-----------|
| POST | `/api/auth/register` | qualquer um (201) |
| POST | `/api/auth/login` | qualquer um (200, cria a sessão) |
| POST | `/api/auth/logout` | qualquer um (200) |
| GET | `/api/auth/me` | logado (401 sem sessão) |
| POST | `/api/auth/tornar-prestador` | cliente logado (400 se já for prestador) |
| GET | `/api/servicos/catalogo` | logado |
| GET | `/api/servicos/meus` | prestador |
| GET | `/api/servicos/:id` | logado |
| POST | `/api/servicos` | prestador (201) |
| POST | `/api/contratacoes` | cliente ou prestador (201) |
| GET | `/api/contratacoes/minhas` | logado |
| GET | `/api/contratacoes/recebidas` | prestador |
| PATCH | `/api/contratacoes/:id` | cliente (cancelar, se pendente) ou prestador (aceitar/recusar/concluir) |

As rotas HTML antigas (`/login`, `/servicos/...`, `/contratacoes/...`)
continuam funcionando normalmente. O admin também tem endpoints JSON
em `/api/admin` (só para administradores logados; sem sessão, 401;
logado sem ser admin, 403; erros sempre `{"erro": "mensagem"}`),
além das páginas HTML em `/admin`.

| Método | Rota | Corpo / resposta |
|--------|------|------------------|
| GET | `/api/admin/` | Contagens: `total_usuarios`, `total_servicos`, `total_contratacoes`, `total_admins` |
| GET | `/api/admin/usuarios` | Lista de usuários (`id`, `nome`, `email`, `tipo`, sem `senha_hash`) |
| PATCH | `/api/admin/usuarios/:id/tipo` | Corpo `{"tipo": "cliente" \| "prestador" \| "admin"}`; tipo inválido, 400; usuário inexistente, 404; não pode alterar o próprio tipo nem rebaixar o último admin, 400 |
| DELETE | `/api/admin/usuarios/:id` | Exclui em cascata; responde `{"ok": true}`; usuário inexistente, 404; não pode excluir a si mesmo nem o último admin, 400 |
| GET | `/api/admin/servicos` | Lista de serviços |
| DELETE | `/api/admin/servicos/:id` | Exclui o serviço e as contratações vinculadas; responde `{"ok": true}`; serviço inexistente, 404 |
| GET | `/api/admin/contratacoes` | Lista de contratações (`id`, `status`, `data_agendada`, `hora_agendada`, `cliente_id`, `cliente_nome`, `servico_id`, `servico_titulo`, `servico` com `titulo`, `preco` e `prestador_nome`) |
| PATCH | `/api/admin/contratacoes/:id/status` | Corpo `{"status": "aceito" \| "recusado" \| "cancelado" \| "concluido"}`; status ou transição inválida, 400; contratação inexistente, 404 |

As transições de status do admin seguem a máquina de estados normal
(pendente → aceito / recusado / cancelado; aceito → concluído /
cancelado), com a exceção de que o admin também pode cancelar um
pedido aceito.

## Super Usuário (Administrador)

Não existe senha padrão de admin no código. Crie o primeiro admin com:

```bash
python criar_admin.py --email admin@exemplo.com --senha SUA_SENHA
```

Se preferir não passar a senha na linha de comando, omita `--senha` e
ela será pedida de forma oculta. Opcionalmente, passe `--nome`.

- Se o e-mail ainda não existir, um usuário ADMIN é criado.
- Se o e-mail já existir, o usuário é promovido a ADMIN (a senha não muda).

Depois, faça login com esse e-mail e acesse **`/admin`** (há também um
botão "Área do Admin" na barra superior e um cartão no painel, visíveis
apenas para quem é admin). Quem não é admin e tentar abrir `/admin`
recebe "Acesso negado" e volta ao painel.

O admin pode:

- Ver contagens de usuários, serviços, contratações e administradores.
- Listar usuários, alterar o tipo (cliente / prestador / admin) e excluir usuários.
- Listar serviços e excluir serviços.
- Listar contratações e alterar o status (pendente → aceito / recusado /
  cancelado; aceito → concluído / cancelado).

### Regras de segurança e de exclusão

- O admin não pode excluir a si mesmo nem alterar o próprio tipo.
- Não é possível rebaixar ou excluir o último administrador.
- **Excluir um usuário remove, em cascata, os serviços dele e todas as
  contratações vinculadas** (as que ele fez como cliente e as recebidas
  nos serviços dele). Sem isso, o banco recusaria a exclusão por chave
  estrangeira. O histórico dessas contratações é perdido junto.
- **Excluir um serviço remove as contratações vinculadas a ele**, pelo
  mesmo motivo.

## Estrutura

```
run.py
criar_admin.py
requirements.txt
app/
  __init__.py        # create_app(), registra os blueprints
  config.py          # SECRET_KEY e URI do PostgreSQL local
  extensions.py      # db = SQLAlchemy()
  blueprints/
    auth.py          # login, registro, logout, dashboard, tornar-prestador
    servico.py       # /servicos: cadastrar, meus-serviços, catálogo
    contratacao.py   # /contratacoes: agendar, atualizar-status, minhas, recebidas
    admin.py         # /admin: painel, usuários, serviços, contratações
  models/            # Usuario (TipoUsuario: cliente/prestador/admin), Servico, Contratacao
  repositories/      # acesso ao banco
  services/          # regras de negócio (inclui admin_service.py)
  templates/         # Jinja2 (inclui admin_*.html)
```
