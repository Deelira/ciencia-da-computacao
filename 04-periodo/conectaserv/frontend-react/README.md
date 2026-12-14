# ConectaServ — Frontend

Frontend do ConectaServ (marketplace de serviços), trabalho da faculdade — segunda nota: integração com o backend Flask.

React + Vite, seguindo o padrão do professor (API JSON em `/api/*`, front separado na porta **5173**).

## Rodar o projeto

```bash
npm install
npm run dev
```

O app abre em [http://localhost:5173](http://localhost:5173).

O backend precisa estar rodando em [http://localhost:5000](http://localhost:5000) com a API descrita em [`API_CONTRACT.md`](./API_CONTRACT.md). Sem o backend, as telas mostram a mensagem de erro de conexão.

## Scripts

| Comando | O que faz |
|---------|-----------|
| `npm run dev` | Sobe o servidor de desenvolvimento (porta 5173) |
| `npm run build` | Gera a versão de produção em `dist/` |
| `npm run preview` | Serve o build de produção localmente |

## Estrutura

```
src/
  api.js                  # fetch central (credentials: "include") + funções por recurso
  App.jsx                 # rotas (react-router-dom)
  main.jsx                # BrowserRouter + AuthProvider
  index.css               # estilo global
  context/
    AuthContext.jsx       # usuário logado (GET /auth/me), login, logout
  components/
    Layout.jsx            # cabeçalho, navegação e rodapé
    ProtectedRoute.jsx    # redireciona para /login sem usuário logado
  pages/
    Login.jsx             # /login
    Register.jsx          # /register
    Dashboard.jsx         # / (atalhos + "tornar-se prestador")
    Catalogo.jsx          # /catalogo
    ServicoNovo.jsx       # /servicos/novo (só prestador)
    MeusServicos.jsx      # /servicos/meus
    Agendar.jsx           # /contratacoes/agendar/:servicoId
    MinhasContratacoes.jsx # /contratacoes/minhas (cancelar se pendente)
    Recebidas.jsx         # /contratacoes/recebidas (aceitar/recusar/concluir)
  utils/
    format.js             # preço em R$, data DD/MM/YYYY, rótulos de status
```

## Contrato da API

Toda a especificação que o backend precisa implementar está em [`API_CONTRACT.md`](./API_CONTRACT.md): endpoints, corpos, respostas, erros `{"erro": "..."}`, autenticação por sessão (cookie) e CORS com credenciais.
