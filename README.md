# Sistema de Gerenciamento de Informações de Importação

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-%23ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/Apache_Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Swagger">
  <img src="https://img.shields.io/badge/Lombok-BC3020?style=for-the-badge&logo=lombok&logoColor=white" alt="Lombok">
</p>

## Sobre o Projeto
Este projeto é uma API REST desenvolvida em **Java (Spring Boot)** para o gerenciamento completo de processos e informações relacionadas a importações. O sistema centraliza dados essenciais para o fluxo de importação, permitindo o controle de processos, fabricantes, produtos, itens de processo, proforma invoices, notas fiscais, especificações técnicas, especificações de configuração e datasheets.

## Tecnologias Utilizadas
- **Java 17** [![Java](https://img.shields.io/badge/Java-17-%23ED8B00?style=flat&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
- **Spring Boot** [![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
  - Spring Web MVC
  - Spring Data JPA
- **MySQL** [![MySQL](https://img.shields.io/badge/MySQL-005C84?style=flat&logo=mysql&logoColor=white)](https://www.mysql.com/)
- **Apache Maven** [![Maven](https://img.shields.io/badge/Apache_Maven-C71A36?style=flat&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
- **SpringDoc OpenAPI (Swagger UI)** [![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat&logo=swagger&logoColor=black)](https://swagger.io/)
- **Project Lombok** [![Lombok](https://img.shields.io/badge/Lombok-BC3020?style=flat&logo=lombok&logoColor=white)](https://projectlombok.org/)

## Módulos e Endpoints da API
A aplicação expõe os seguintes recursos e métodos HTTP sob o prefixo `/v1`:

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
- `GET /v1/processo` - Listagem de processos (com filtros opcionais: `id_Fabricante`, `modal`, `trade`).
- `GET /v1/processo/{id}` - Consulta de processo por ID.
- `GET /v1/processo/codigo/{codigoProcesso}` - Consulta de processo por código.
- `GET /v1/processo/{id}/itens` - Lista os itens vinculados ao processo.
- `GET /v1/processo/{id}/invoice` - Lista as faturas pró-forma do processo.
- `GET /v1/processo/{id}/notafiscal` - Lista as notas fiscais do processo.
- `GET /v1/processo/{id}/completo` - Retorna o processo com seus itens, faturas pró-forma e notas fiscais em uma única resposta.
- `PUT /v1/processo/{id}` - Atualização de um processo existente.

> Os filtros `modal` e `trade` não diferenciam maiúsculas de minúsculas. Os filtros podem ser combinados; sem nenhum filtro, todos os processos são retornados.
>
> Exemplo: `GET /v1/processo?id_Fabricante=1&modal=aereo`

### 2. Fabricantes (`/v1/fabricante`)
- `POST /v1/fabricante` - Cadastro de um novo fabricante.
- `GET /v1/fabricante` - Listagem de todos os fabricantes.
- `GET /v1/fabricante/{id}` - Busca de fabricante por ID.
- `GET /v1/fabricante/{id}/produtos` - Lista produtos vinculados ao fabricante.
- `GET /v1/fabricante/{id}/processos` - Lista processos vinculados ao fabricante.
- `PUT /v1/fabricante/{id}` - Atualização de um fabricante existente.
- `DELETE /v1/fabricante/{id}` - Remoção de um fabricante.

### 3. Produtos (`/v1/produtos`)
- `POST /v1/produtos` - Cadastro de um novo produto.
- `GET /v1/produtos` - Listagem de produtos (com filtros opcionais: `id_fabricante`, `tipo`, `codigo_atual`).
- `GET /v1/produtos/{id}` - Busca de produto por ID.
- `GET /v1/produtos/{id}/especificacao` - Consulta a especificação técnica do produto.
- `GET /v1/produtos/{id}/datasheet` - Consulta o datasheet do produto.
- `GET /v1/produtos/{id}/completo` - Retorna o produto com especificação técnica e datasheet em uma única resposta.
- `PUT /v1/produtos/{id}` - Atualização de um produto existente.
- `PUT /v1/produtos/{id}/especificacaotecnica` - Cria ou atualiza a especificação técnica do produto.
- `PUT /v1/produtos/{id}/datasheet` - Cria ou atualiza o datasheet do produto.

### 4. Itens de Processo (`/v1/itemprocesso`)
- `POST /v1/itemprocesso` - Cadastro e gerenciamento de item de processo.

### 5. Proforma Invoice (`/v1/proformainvoice`)
- `POST /v1/proformainvoice` - Cadastro de fatura pró-forma.

### 6. Nota Fiscal (`/v1/notafiscal`)
- `POST /v1/notafiscal` - Cadastro de nota fiscal de importação.

### 7. Especificação Técnica (`/v1/especificacaotecnica`)
- `GET /v1/especificacaotecnica` - Listagem de todas as especificações técnicas.
- `GET /v1/especificacaotecnica/{id}` - Busca de especificação técnica por ID.

> O cadastro e a atualização são feitos por `PUT /v1/produtos/{id}/especificacaotecnica`.

### 8. Especificação de Configuração (`/v1/especificacaoconfiguracao`)
- `POST /v1/especificacaoconfiguracao` - Registro de especificação de configuração.

### 9. Datasheet (`/v1/datasheet`)
- `GET /v1/datasheet` - Listagem de todos os datasheets.
- `GET /v1/datasheet/{id}` - Busca de datasheet por ID.

> O cadastro e a atualização são feitos por `PUT /v1/produtos/{id}/datasheet`.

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

O banco de dados padrão configurado é `qualidade` (`jdbc:mysql://localhost:3306/qualidade?createDatabaseIfNotExist=true`), com criação automática de tabelas (`ddl-auto: update`).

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
