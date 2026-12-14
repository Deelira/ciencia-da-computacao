# Contrato da API — ConectaServ

Este documento define o contrato que o **frontend** (`conectaserv-frontend`, React + Vite na porta **5173**) espera do **backend** (Flask, porta **5000**). A dupla responsável pelo backend deve implementar os endpoints exatamente como descrito aqui.

## Base e formato

- **Base URL:** `http://localhost:5000/api`
- **Formato:** todas as requisições e respostas usam JSON (`Content-Type: application/json`).
- **Erros:** sempre no formato do professor — `{"erro": "mensagem"}` — com o status HTTP adequado:
  - `400` — dados inválidos ou regra de negócio violada (ex.: e-mail já cadastrado, preço inválido, contratar o próprio serviço).
  - `401` — não autenticado (sem sessão ou sessão inválida).
  - `403` — autenticado, mas sem permissão (ex.: cliente tentando cadastrar serviço).
  - `404` — recurso não encontrado (ex.: serviço ou contratação inexistente).
  - `201` — criado com sucesso (cadastro, login não: login é `200`, serviço e contratação).
  - `204` — sem conteúdo (opcional; o front não depende dele).

## Autenticação — sessão (cookie)

O login é por **sessão do Flask** (cookie), igual ao backend atual (`session['usuario_id']`):

1. `POST /auth/login` cria a sessão. O navegador guarda o cookie.
2. Todas as chamadas seguintes enviam o cookie automaticamente porque o front usa `fetch(..., { credentials: "include" })` em **todas** as requisições (ver `src/api.js`).
3. `GET /auth/me` diz quem está logado; sem sessão, responde `401`.

### CORS (obrigatório no backend)

O front roda em origem diferente (`http://localhost:5173` → `http://localhost:5000`), então o backend precisa liberar o CORS **com credenciais**:

```python
from flask_cors import CORS

CORS(app, resources={r"/api/*": {
    "origins": ["http://localhost:5173", "http://127.0.0.1:5173"],
    "supports_credentials": True,
}})
```

Sem `supports_credentials=True`, o cookie de sessão não atravessa a origem e o login "não segura" — o `GET /auth/me` sempre responderá `401`. No Flask, atenção também ao cookie de sessão: em `localhost` o padrão (`SameSite=Lax`) funciona com `fetch(..., { credentials: "include" })`, mas se o cookie for configurado com `SameSite=None`, é obrigatório `Secure=True` (só funciona em HTTPS).

## Endpoints

### Auth

| Método | Rota | Corpo | Sucesso | Erros |
|--------|------|-------|---------|-------|
| POST | `/auth/register` | `{ "nome": "Ana", "email": "ana@email.com", "senha": "123456", "tipo": "cliente" }` | `201 { "id": 1, "nome": "Ana", "email": "ana@email.com", "tipo": "cliente" }` | `400 {"erro": ...}` — nome vazio, e-mail inválido, senha com menos de 6 caracteres, e-mail já cadastrado |
| POST | `/auth/login` | `{ "email": "ana@email.com", "senha": "123456" }` | `200 { "id": 1, "nome": "Ana", "email": "ana@email.com", "tipo": "cliente" }` (cria a sessão) | `401 {"erro": "E-mail ou senha inválidos."}` |
| POST | `/auth/logout` | — | `200` (corpo pode ser `{}` ou uma mensagem; o front ignora o corpo) | — |
| GET | `/auth/me` | — | `200 { "id": 1, "nome": "Ana", "email": "ana@email.com", "tipo": "cliente" }` | `401 {"erro": ...}` |
| POST | `/auth/tornar-prestador` | — | `200 { "id": 1, "nome": "Ana", "email": "ana@email.com", "tipo": "prestador" }` (usuário atualizado) | `401` sem login · `400 {"erro": "Você já é um prestador."}` |

- `tipo` no cadastro aceita `"cliente"` ou `"prestador"` (o padrão é `"cliente"` quando omitido).
- **Nunca** devolver `senha_hash` nas respostas.

### Serviços

| Método | Rota | Corpo | Sucesso | Erros |
|--------|------|-------|---------|-------|
| GET | `/servicos/catalogo` | — | `200 [ { "id": 1, "titulo": "Limpeza residencial", "descricao": "...", "preco": 150.0, "prestador_id": 2, "prestador_nome": "Carlos" } ]` | `401` sem login |
| GET | `/servicos/meus` | — | `200 [ ... ]` — só os serviços do prestador logado, no mesmo formato do catálogo | `401` sem login · `403` se não for prestador |
| POST | `/servicos` | `{ "titulo": "...", "descricao": "...", "preco": 150.0 }` | `201 { "id": 1, "titulo": "...", "descricao": "...", "preco": 150.0, "prestador_id": 2, "prestador_nome": "Carlos" }` | `401` sem login · `403` se não for prestador · `400 {"erro": ...}` — título/descrição vazios, preço inválido ou ≤ 0 |
| PATCH | `/servicos/:id` | `{ "titulo": "...", "descricao": "...", "preco": 150.0 }` | `200` — o serviço atualizado, no mesmo formato do POST acima | `401` sem login · `403` se o serviço for de outro prestador · `400 {"erro": ...}` — título/descrição vazios, preço inválido ou ≤ 0 · `404` serviço inexistente |
| DELETE | `/servicos/:id` | — | `200 { "ok": true }` — apaga o serviço do prestador logado | `401` sem login · `403` se o serviço for de outro prestador · `404` serviço inexistente |

- `preco` é **número** (float), não string. O front envia `Number(preco)`.
- O catálogo exige login (igual ao backend atual, que redireciona para o login).

### Contratações

| Método | Rota | Corpo | Sucesso | Erros |
|--------|------|-------|---------|-------|
| POST | `/contratacoes` | `{ "servico_id": 1, "data_agendada": "2026-12-15", "hora_agendada": "14:30" }` | `201 { "id": 1, "status": "pendente", "data_agendada": "2026-12-15", "hora_agendada": "14:30", "cliente_id": 1, "servico_id": 1, "servico": { "titulo": "...", "preco": 150.0, "prestador_nome": "Carlos" } }` | `401` sem login · `400 {"erro": ...}` — serviço inexistente, contratar o próprio serviço, data/hora inválidas |
| GET | `/contratacoes/minhas` | — | `200 [ ... ]` — contratações do cliente logado, no formato do POST acima | `401` sem login |
| GET | `/contratacoes/recebidas` | — | `200 [ ... ]` — pedidos dos serviços do prestador logado, no mesmo formato | `401` sem login · `403` se não for prestador |
| PATCH | `/contratacoes/:id` | `{ "status": "aceito" }` | `200` — a contratação atualizada, no mesmo formato do POST acima | `401` sem login · `403` sem permissão · `400 {"erro": ...}` — status inválido ou transição não permitida · `404` contratação inexistente |

- `data_agendada` é string `"YYYY-MM-DD"`; `hora_agendada` é string `"HH:MM"`. O front envia exatamente assim e espera receber de volta no mesmo formato.
- `status` aceitos: `"pendente"`, `"aceito"`, `"recusado"`, `"concluido"`, `"cancelado"`.
- Transições válidas (já implementadas nos services do backend):
  - `cancelado`: só o **cliente** dono do pedido, e só quando está `pendente`.
  - `aceito` / `recusado`: só o **prestador** do serviço, e só quando está `pendente`.
  - `concluido`: só o **prestador** do serviço, e só quando está `aceito`.

### Administração (só usuários com tipo `"admin"`)

O painel de super admin do front (`/admin`) consome estes endpoints. Todos exigem login (`401` sem sessão) e tipo `"admin"` (`403` para cliente e prestador). Erros sempre `{"erro": "..."}`. Nunca devolvem `senha_hash`.

| Método | Rota | Corpo | Sucesso | Erros |
|--------|------|-------|---------|-------|
| GET | `/admin` | — | `200 { "total_usuarios": 3, "total_servicos": 2, "total_contratacoes": 1, "total_admins": 1 }` | `401` sem login · `403` se não for admin |
| GET | `/admin/usuarios` | — | `200 [ { "id": 1, "nome": "Ana", "email": "ana@email.com", "tipo": "cliente" } ]` | `401` sem login · `403` se não for admin |
| PATCH | `/admin/usuarios/:id/tipo` | `{ "tipo": "prestador" }` | `200` — o usuário atualizado, no mesmo formato da linha acima | `401` sem login · `403` se não for admin · `400 {"erro": ...}` — tipo inválido, mudar o próprio tipo ou rebaixar o último admin · `404` usuário inexistente |
| DELETE | `/admin/usuarios/:id` | — | `200 { "ok": true }` — apaga em cascata os serviços e as contratações do usuário | `401` sem login · `403` se não for admin · `400 {"erro": ...}` — excluir a própria conta ou o último admin · `404` usuário inexistente |
| GET | `/admin/servicos` | — | `200 [ { "id": 1, "titulo": "Limpeza residencial", "descricao": "...", "preco": 150.0, "prestador_id": 2, "prestador_nome": "Carlos" } ]` | `401` sem login · `403` se não for admin |
| DELETE | `/admin/servicos/:id` | — | `200 { "ok": true }` — apaga o serviço e as contratações dele | `401` sem login · `403` se não for admin · `404` serviço inexistente |
| GET | `/admin/contratacoes` | — | `200 [ ... ]` — no mesmo formato de `POST /contratacoes`, com `cliente_nome` e `servico_titulo` a mais | `401` sem login · `403` se não for admin |
| PATCH | `/admin/contratacoes/:id/status` | `{ "status": "aceito" }` | `200` — a contratação atualizada, no formato de `GET /admin/contratacoes` | `401` sem login · `403` se não for admin · `400 {"erro": ...}` — status inválido ou transição não permitida · `404` contratação inexistente |

- As contagens ficam em `GET /api/admin` (a rota `/api/admin/contagens` **não** existe).
- `tipo` no PATCH aceita `"cliente"`, `"prestador"` ou `"admin"`.
- Transições de status permitidas para o admin (`TRANSICOES_ADMIN` no backend):
  - `pendente` → `aceito`, `recusado` ou `cancelado`;
  - `aceito` → `concluido` ou `cancelado`;
  - `recusado`, `concluido` e `cancelado` são finais e não mudam mais.

## Fluxo das telas (para referência)

| Rota do front | O que faz | Chamadas à API |
|---------------|-----------|----------------|
| `/login` | Login | `POST /auth/login` |
| `/register` | Cadastro (cliente ou prestador) | `POST /auth/register` → redireciona para `/login` |
| `/` (Dashboard) | Dados do usuário, atalhos, botão "Tornar-se prestador" (cliente) | `GET /auth/me` (no carregamento do app), `POST /auth/tornar-prestador` |
| `/catalogo` | Lista todos os serviços | `GET /servicos/catalogo` |
| `/servicos/novo` | Cadastrar serviço (só prestador) | `POST /servicos` |
| `/servicos/meus` | Serviços do prestador logado | `GET /servicos/meus` |
| `/contratacoes/agendar/:servicoId` | Agendar data e hora | `GET /servicos/:servicoId` (para exibir o serviço), `POST /contratacoes` |
| `/contratacoes/minhas` | Contratações do cliente, com Cancelar (se pendente) | `GET /contratacoes/minhas`, `PATCH /contratacoes/:id` |
| `/contratacoes/recebidas` | Pedidos do prestador, com Aceitar/Recusar (se pendente) e Concluir (se aceito) | `GET /contratacoes/recebidas`, `PATCH /contratacoes/:id` |
| `/admin` | Painel de super admin (só admin): contagens, usuários, serviços e contratações | `GET /admin`, `GET /admin/usuarios`, `PATCH /admin/usuarios/:id/tipo`, `DELETE /admin/usuarios/:id`, `GET /admin/servicos`, `DELETE /admin/servicos/:id`, `GET /admin/contratacoes`, `PATCH /admin/contratacoes/:id/status` |

Sem usuário logado, qualquer rota protegida redireciona para `/login`.

## Sugestões para a dupla (não obrigatórias)

- ~~**Adicionar `GET /servicos/:id`**~~ — **implementado em 10/12/2026**: a tela de agendamento agora busca o serviço direto por id (`GET /servicos/:id`) em vez de baixar o catálogo inteiro.
- **`POST /auth/register` com login automático**: se o cadastro já criasse a sessão, o front poderia ir direto para o Dashboard. Hoje o front redireciona para o login após o cadastro — funciona dos dois jeitos, mas avise se mudarem o comportamento.
- **Padronizar o `204`**: o professor usa `204` sem corpo no DELETE. Se algum endpoint devolver `204`, o front já trata (corpo vazio não quebra o `request()`).
