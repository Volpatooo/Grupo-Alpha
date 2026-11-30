## Documentação da API — Swagger

A API REST possui documentação interativa desenvolvida com Swagger e Springdoc OpenAPI.

Com a aplicação em execução, a documentação pode ser acessada em:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

A documentação contempla 20 endpoints, distribuídos entre:

- Filmes: 8 endpoints.
- Atores: 7 endpoints.
- Usuários: 5 endpoints.

Cada serviço apresenta sua rota, método HTTP, descrição, parâmetros, corpo da requisição e possíveis respostas HTTP, conforme aplicável.

Os endpoints protegidos utilizam autenticação HTTP Basic. Para realizar requisições autenticadas, utilize o botão **Authorize** do Swagger e informe as credenciais de um usuário cadastrado.

Os serviços de gerenciamento de usuários são exclusivos para administradores.