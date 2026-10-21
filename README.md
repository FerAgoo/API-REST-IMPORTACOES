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
A aplicação expõe os seguintes recursos principais sob o prefixo `/v1`:

- **Processos (`/v1/processo`):** Cadastro e consulta de processos de importação por código.
- **Fabricantes (`/v1/fabricante`):** Cadastro e listagem de fabricantes.
- **Produtos (`/v1/produtos`):** Cadastro de produtos vinculados aos processos.
- **Itens de Processo (`/v1/itemprocesso`):** Gerenciamento de itens de processo de importação.
- **Proforma Invoice (`/v1/proformainvoice`):** Gestão de faturas pró-forma.
- **Nota Fiscal (`/v1/notafiscal`):** Controle de notas fiscais de importação.
- **Especificação Técnica (`/v1/especificacaotecnica`):** Registro de especificações técnicas.
- **Especificação de Configuração (`/v1/especificacaoconfiguracao`):** Registro de especificações de configuração.
- **Datasheet (`/v1/datasheet`):** Gerenciamento de fichas técnicas (datasheets).

---

## Pré-requisitos
Antes de executar o projeto, certifique-se de ter instalado:
- **Java Development Kit (JDK) 17** ou superior.
- **Apache Maven**.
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

2. **Execute a aplicação via Maven:**
   ```bash
   mvn spring-boot:run
   ```

3. **Acesse a aplicação:**
   A API estará rodando em `http://localhost:8080`.

---

## Documentação da API (Swagger)
Com a aplicação em execução, a documentação interativa da API pode ser acessada em:
`http://localhost:8080/swagger-ui/index.html`
