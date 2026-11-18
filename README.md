# Sistema de Gerenciamento de Informações de Importação

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-%23ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Apache_Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Swagger">
  <img src="https://img.shields.io/badge/Lombok-BC3020?style=for-the-badge&logo=lombok&logoColor=white" alt="Lombok">
</p>

## Sobre o Projeto
Este projeto é uma API REST desenvolvida em **Java (Spring Boot)** para centralizar as informações de importação de painéis de LED e rastrear a configuração técnica de cada lote.

O sistema liga cada processo de importação ao seu fabricante, aos produtos importados, às proforma invoices e às notas fiscais. Para cada item importado, registra a configuração de fábrica de cada lote: modelo da receiver, scan, versão de firmware, versão do NovaLCT e arquivo de configuração `.rcfgx`. Assim, a partir de um lote ou de uma série, é possível chegar ao produto, ao processo de origem e à configuração técnica correspondente.

## Tecnologias Utilizadas
- **Java 17** [![Java](https://img.shields.io/badge/Java-17-%23ED8B00?style=flat&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
- **Spring Boot 4.1** [![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
  - Spring Web MVC
  - Spring Data JPA (com Specifications para filtros dinâmicos)
  - Bean Validation (Hibernate Validator)
- **MySQL** [![MySQL](https://img.shields.io/badge/MySQL-005C84?style=flat&logo=mysql&logoColor=white)](https://www.mysql.com/)
- **Apache Maven** [![Maven](https://img.shields.io/badge/Apache_Maven-C71A36?style=flat&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
- **MapStruct** - conversão entre entidades e DTOs.
- **SpringDoc OpenAPI (Swagger UI)** [![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat&logo=swagger&logoColor=black)](https://swagger.io/)
- **Project Lombok** [![Lombok](https://img.shields.io/badge/Lombok-BC3020?style=flat&logo=lombok&logoColor=white)](https://projectlombok.org/)

## Módulos e Endpoints da API
A aplicação expõe os seguintes recursos e métodos HTTP sob o prefixo `/v1`.

Os recursos que pertencem a outro são criados a partir do recurso pai:

| Recurso | Criação |
|---|---|
| Item de processo | `POST /v1/processo/{id}/itens` |
| Proforma invoice | `POST /v1/processo/{id}/invoice` |
| Nota fiscal | `POST /v1/processo/{id}/notafiscal` |
| Especificação de configuração (lote) | `POST /v1/itemprocesso/{id}/rastreios` |
| Especificação técnica | `PUT /v1/produtos/{id}/especificacaotecnica` |
| Datasheet | `PUT /v1/produtos/{id}/datasheet` |

### Paginação
Todas as listagens de coleção (`GET /v1/processo`, `/v1/fabricante`, `/v1/produtos`, `/v1/itemprocesso`, `/v1/proformainvoice`, `/v1/notafiscal`, `/v1/especificacaotecnica`, `/v1/especificacaoconfiguracao` e `/v1/datasheet`) são paginadas e aceitam os parâmetros:

- `page` - número da página, começando em `0` (padrão: `0`).
- `size` - itens por página (padrão: `20`, máximo: `100`).
- `sort` - campo e direção, no formato `campo,asc` ou `campo,desc`. Pode ser repetido. O padrão é o id do recurso em ordem crescente.

> Exemplo: `GET /v1/processo?status=ABERTO&page=0&size=10&sort=dataChegada,desc`

A resposta traz os itens em `content` e os metadados em `page`:

```json
{
  "content": [],
  "page": {
    "size": 10,
    "number": 0,
    "totalElements": 42,
    "totalPages": 5
  }
}
```

Um campo de ordenação inexistente retorna `400`. As listagens aninhadas (ex.: `/v1/processo/{id}/itens`) continuam retornando a lista completa.

### 1. Processos (`/v1/processo`)
- `POST /v1/processo` - Cadastro de um novo processo de importação.
- `GET /v1/processo` - Listagem de processos (com filtros opcionais: `id_Fabricante`, `modal`, `trade`, `status`, `chegada_de`, `chegada_ate`).
- `GET /v1/processo/{id}` - Consulta de processo por ID.
- `GET /v1/processo/codigo/{codigoProcesso}` - Consulta de processo por código.
- `GET /v1/processo/{id}/completo` - Retorna o processo com seus itens, faturas pró-forma e notas fiscais em uma única resposta.
- `PUT /v1/processo/{id}` - Atualização completa de um processo.
- `PATCH /v1/processo/{id}` - Atualização parcial: apenas os campos enviados são alterados.
- `DELETE /v1/processo/{id}` - Remoção de um processo sem itens, invoices ou notas fiscais vinculados.
- `POST /v1/processo/{id}/itens` - Adiciona um item ao processo.
- `GET /v1/processo/{id}/itens` - Lista os itens vinculados ao processo.
- `POST /v1/processo/{id}/invoice` - Adiciona uma fatura pró-forma ao processo.
- `GET /v1/processo/{id}/invoice` - Lista as faturas pró-forma do processo.
- `POST /v1/processo/{id}/notafiscal` - Adiciona uma nota fiscal ao processo.
- `GET /v1/processo/{id}/notafiscal` - Lista as notas fiscais do processo.

> Os filtros `modal` e `trade` não diferenciam maiúsculas de minúsculas. `chegada_de` e `chegada_ate` filtram pela data de chegada, no formato `AAAA-MM-DD`. Os filtros podem ser combinados; sem nenhum filtro, todos os processos são retornados.
>
> Valores aceitos para `status`: `ABERTO`, `EMBARCADO`, `DESEMBARACO`, `LIBERADO` e `CANCELADO`. Um processo criado sem status começa como `ABERTO`.
>
> Exemplo: `GET /v1/processo?id_Fabricante=1&status=EMBARCADO&chegada_de=2026-01-01&chegada_ate=2026-06-30`

### 2. Fabricantes (`/v1/fabricante`)
- `POST /v1/fabricante` - Cadastro de um novo fabricante.
- `GET /v1/fabricante` - Listagem de fabricantes.
- `GET /v1/fabricante/{id}` - Busca de fabricante por ID.
- `GET /v1/fabricante/{id}/produtos` - Lista produtos vinculados ao fabricante.
- `GET /v1/fabricante/{id}/processos` - Lista processos vinculados ao fabricante.
- `PUT /v1/fabricante/{id}` - Atualização de um fabricante existente.
- `DELETE /v1/fabricante/{id}` - Remoção de um fabricante sem produtos ou processos vinculados.

### 3. Produtos (`/v1/produtos`)
- `POST /v1/produtos` - Cadastro de um novo produto.
- `GET /v1/produtos` - Listagem de produtos (com filtros opcionais: `id_fabricante`, `tipo`, `codigo_atual`).
- `GET /v1/produtos/{id}` - Busca de produto por ID.
- `GET /v1/produtos/{id}/especificacao` - Consulta a especificação técnica do produto.
- `GET /v1/produtos/{id}/datasheet` - Consulta o datasheet do produto.
- `GET /v1/produtos/{id}/completo` - Retorna o produto com especificação técnica e datasheet em uma única resposta.
- `PUT /v1/produtos/{id}` - Atualização completa de um produto.
- `PATCH /v1/produtos/{id}` - Atualização parcial: apenas os campos enviados são alterados.
- `DELETE /v1/produtos/{id}` - Remoção de um produto sem itens de processo vinculados. A especificação técnica e o datasheet do produto são removidos junto.
- `PUT /v1/produtos/{id}/especificacaotecnica` - Cria ou atualiza a especificação técnica do produto.
- `PUT /v1/produtos/{id}/datasheet` - Cria ou atualiza o datasheet do produto.

### 4. Itens de Processo (`/v1/itemprocesso`)
- `GET /v1/itemprocesso` - Listagem de itens (com filtros opcionais: `id_processo`, `id_produto`).
- `GET /v1/itemprocesso/{id}` - Busca de item por ID.
- `PUT /v1/itemprocesso/{id}` - Atualização de um item existente.
- `DELETE /v1/itemprocesso/{id}` - Remoção de um item sem especificações de configuração vinculadas.
- `POST /v1/itemprocesso/{id}/rastreios` - Registra a especificação de configuração de um lote do item.
- `GET /v1/itemprocesso/{id}/rastreios` - Lista as especificações de configuração do item.

> O cadastro é feito por `POST /v1/processo/{id}/itens`.

### 5. Proforma Invoice (`/v1/proformainvoice`)
- `GET /v1/proformainvoice` - Listagem de faturas pró-forma.
- `GET /v1/proformainvoice/{id}` - Busca de fatura pró-forma por ID.
- `PUT /v1/proformainvoice/{id}` - Atualização de uma fatura pró-forma existente.
- `DELETE /v1/proformainvoice/{id}` - Remoção de uma fatura pró-forma.

> O cadastro é feito por `POST /v1/processo/{id}/invoice`.

### 6. Nota Fiscal (`/v1/notafiscal`)
- `GET /v1/notafiscal` - Listagem de notas fiscais.
- `GET /v1/notafiscal/{id}` - Busca de nota fiscal por ID.
- `PUT /v1/notafiscal/{id}` - Atualização de uma nota fiscal existente.
- `DELETE /v1/notafiscal/{id}` - Remoção de uma nota fiscal.

> O cadastro é feito por `POST /v1/processo/{id}/notafiscal`.

### 7. Especificação Técnica (`/v1/especificacaotecnica`)
- `GET /v1/especificacaotecnica` - Listagem de especificações técnicas.
- `GET /v1/especificacaotecnica/{id}` - Busca de especificação técnica por ID.
- `DELETE /v1/especificacaotecnica/{id}` - Remoção de uma especificação técnica.

> O cadastro e a atualização são feitos por `PUT /v1/produtos/{id}/especificacaotecnica`.

### 8. Especificação de Configuração (`/v1/especificacaoconfiguracao`)
- `GET /v1/especificacaoconfiguracao` - Listagem de especificações de configuração (com filtros opcionais: `id_item`, `serie`, `lote`).
- `GET /v1/especificacaoconfiguracao/{id}` - Busca de especificação de configuração por ID.
- `PUT /v1/especificacaoconfiguracao/{id}` - Atualização de uma especificação de configuração existente.
- `DELETE /v1/especificacaoconfiguracao/{id}` - Remoção de uma especificação de configuração.

> O cadastro é feito por `POST /v1/itemprocesso/{id}/rastreios`. Os filtros `serie` e `lote` não diferenciam maiúsculas de minúsculas, mas exigem o valor completo.
>
> Exemplo: `GET /v1/especificacaoconfiguracao?lote=L2409-A`

### 9. Datasheet (`/v1/datasheet`)
- `GET /v1/datasheet` - Listagem de datasheets.
- `GET /v1/datasheet/{id}` - Busca de datasheet por ID.
- `DELETE /v1/datasheet/{id}` - Remoção de um datasheet.

> O cadastro e a atualização são feitos por `PUT /v1/produtos/{id}/datasheet`.

---

## Tratamento de Erros
Os erros são retornados em um formato padronizado:

```json
{
  "message": "Dados inválidos",
  "status": 400,
  "erros": [
    { "campo": "codigoProcesso", "mensagem": "não deve estar em branco" }
  ]
}
```

O campo `erros` só aparece em falhas de validação do corpo da requisição.

| Status | Quando ocorre |
|---|---|
| `400` | Corpo inválido ou malformado, parâmetro com tipo ou formato errado, campo de ordenação inexistente, período de chegada invertido, data de chegada ou previsão anterior ao embarque, ou exclusão de um registro que ainda possui vínculos. |
| `404` | Registro não encontrado, inclusive quando um id informado no corpo (fabricante, produto) não existe. |
| `409` | Código já cadastrado: código do processo, código do produto, nome do fabricante, código da proforma invoice ou da nota fiscal. |

---

## Pré-requisitos
Antes de executar o projeto, certifique-se de ter instalado:
- **Java Development Kit (JDK) 17**.
  - Versões muito novas do JDK (ex.: 27) não são suportadas pela versão do Lombok usada no projeto e causam `ExceptionInInitializerError` na compilação. No IntelliJ, defina o SDK do projeto como 17 em **File → Project Structure → Project**.
- **Apache Maven** (opcional: o projeto inclui o Maven Wrapper, `mvnw`).
- **MySQL Server** rodando localmente ou em servidor acessível.

---

## Configuração do Ambiente

O projeto utiliza variáveis de ambiente para autenticação no banco de dados MySQL (conforme definido em `application.yaml`):

- `DATABASE_USERNAME`: Usuário do MySQL (ex: `root`)
- `DATABASE_PASSWORD`: Senha do MySQL

O banco de dados padrão configurado é `Consulta` (`jdbc:mysql://localhost:3306/Consulta?createDatabaseIfNotExist=true`), criado automaticamente na primeira execução, com criação automática de tabelas (`ddl-auto: update`).

---

## Como Rodar o Projeto

1. **Defina as variáveis de ambiente** no seu terminal:
   - **Windows (PowerShell):**
     ```powershell
     $env:DATABASE_USERNAME="seu_usuario"
     $env:DATABASE_PASSWORD="sua_senha"
     ```
   - **Linux / macOS:**
     ```bash
     export DATABASE_USERNAME="seu_usuario"
     export DATABASE_PASSWORD="sua_senha"
     ```

2. **Execute a aplicação via Maven Wrapper:**
   - **Windows:**
     ```powershell
     .\mvnw.cmd spring-boot:run
     ```
   - **Linux / macOS:**
     ```bash
     ./mvnw spring-boot:run
     ```

3. **Acesse a aplicação:**
   A API estará rodando em `http://localhost:8080`.

---

## Documentação da API (Swagger)
Com a aplicação em execução, a documentação interativa da API pode ser acessada em:
`http://localhost:8080/swagger-ui/index.html`
