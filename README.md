<div align="center">
  <img src="assets/LogoAcheiQI.png" alt="Logo AcheiQI" width="140" />

  # AcheiQI — Back-end (API REST)

  **API RESTful de achados e perdidos, autenticação e gestão de mídia para a comunidade acadêmica da QI Faculdade e Escola Técnica.**

  ![Java 25](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
  ![Spring Framework](https://img.shields.io/badge/Spring%20Framework-4.2.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
  ![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT%20-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
  ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
  ![Supabase](https://img.shields.io/badge/Supabase-Storage-3ECF8E?style=for-the-badge&logo=supabase&logoColor=white)
</div>

---

## Visão Geral

A **AcheiQI API** é o serviço back-end responsável por toda a regra de negócio, autenticação, persistência relacional e hospedagem de imagens do **AcheiQI**, plataforma colaborativa de achados e perdidos desenvolvida para conectar alunos, professores e funcionários das unidades da **QI Faculdade e Escola Técnica**.

Este projeto foi idealizado e desenvolvido em dupla por **Matheus G. Issler** e **Pedro Damin**, consolidando na prática os conhecimentos de arquitetura de software, desenvolvimento de APIs REST, modelagem de banco de dados e integração em nuvem adquiridos ao longo de todo o curso **Técnico em Informática para Internet** na QI Faculdade e Escola Técnica.

A base de código foi estruturada com foco em **arquitetura limpa, modularidade e clareza didática** para facilitar a manutenção evolutiva e o entendimento conjunto da equipe, seguindo o padrão internacional de mercado com **código-fonte, identificadores e comentários padronizados em inglês**.

> [!NOTE]
> **Arquitetura Multi-repositório:** Este repositório contém exclusivamente o **Back-end (API REST)**, executado por padrão na porta **`8090`**. Para conhecer a interface móvel que consome estes serviços, acesse o repositório [**AcheiQI Front-end (Android)**](https://github.com/Issler78/achei-qi-mobile).

---

## Funcionalidades Principais

* **Mural Público e Filtragem Dinâmica:** Disponibilização aberta dos objetos encontrados cadastrados no sistema, com suporte a filtragem opcional por categoria via query parameter.
* **Dados para Conexão Direta via WhatsApp:** Retorno estruturado dos dados de contato e vínculo institucional de quem encontrou o objeto (`finder`), permitindo que o aplicativo mobile inicie uma conversa direta no WhatsApp sem intermediários.
* **Autenticação e Publicação Protegida:** Fluxo completo de cadastro e login de usuários com geração de token **JWT (Bearer)** para controle de acesso nas rotas privadas de registro de novos itens.
* **Upload de Imagens em Nuvem:** Recebimento de fotografias codificadas em Base64, conversão binária em memória e hospedagem automatizada em bucket público no **Supabase Storage**.
* **Endpoints de Metadados:** Fornecimento dinâmico de listas padronizadas (categorias de itens, unidades da QI e vínculos institucionais) para alimentar os seletores e formulários do front-end sem valores estáticos.

---

## Stack Tecnológica e Arquitetura

* **[Java 25](https://openjdk.org/):** Plataforma principal da aplicação, aproveitando recursos modernos da linguagem para concisão, legibilidade e desempenho.
* **[Spring Framework 4.2.0](https://spring.io/):** Base estrutural da aplicação web, injeção de dependências e configuração da camada REST.
* **[Spring Security + JWT](https://spring.io/projects/spring-security):** Controle de autenticação e autorização baseado em tokens (`Authorization: Bearer <token>`), mantendo o mural público aberto e protegendo as rotas de escrita.
* **[Spring Data JPA + PostgreSQL](https://spring.io/projects/spring-data-jpa):** Mapeamento objeto-relacional (ORM) e persistência transacional dos usuários e registros de objetos encontrados.
* **[Spring RestClient + Supabase Storage](https://supabase.com/docs/guides/storage):** Cliente HTTP nativo do Spring utilizado para integrar diretamente com a API de armazenamento do Supabase e publicar imagens em nuvem.
* **[SpringDoc OpenAPI (Swagger)](https://springdoc.org/):** Geração automática da especificação OpenAPI 3 e interface interativa para inspeção e testes dos endpoints.

### Destaques Arquiteturais

* **Pipeline de Upload de Imagens (`ImageUploaderService`):**
  1. O `ItemController` recebe o payload JSON de criação do item contendo a propriedade `imageBase64`.
  2. O `ImageUploaderService` valida e decodifica a string Base64 para um array de bytes (`byte[]`).
  3. Utilizando o `RestClient` nativo do Spring, o serviço dispara uma requisição `POST` autenticada para o bucket público `acheiqi-images` no **Supabase Storage**.
  4. Após a confirmação do upload, a API monta a URL pública definitiva da imagem e a persiste no **PostgreSQL** vinculada ao registro do objeto.

* **Padronização de Contratos (`/dtos`):**
  Todos os objetos de entrada (`Request`) e saída (`Response`) são isolados no pacote `dtos`. Esse desacoplamento impede a exposição direta das entidades JPA na camada web, garante validações declarativas com Bean Validation e mantém contratos estáveis para o cliente Android.

* **Conversor Customizado de Enums (`StringToItemCategoryConverter`):**
  Implementação de `Converter<String, itemCategoryEnum>` registrada no contexto web do Spring. Permite que o filtro de categorias (`GET /items?category=...`) aceite de forma *case-insensitive* tanto o identificador técnico do enum (ex.: `ELECTRONICS`) quanto o rótulo legível em português (ex.: `Eletrônicos`), aumentando a resiliência da integração com o front-end.

---

## Referência Completa dos Endpoints

### Documentação Interativa (Swagger / OpenAPI)

Com a aplicação em execução na porta **`8090`**, toda a especificação da API pode ser explorada e testada diretamente pelo navegador:

* **Interface Visual (Swagger UI):** `http://localhost:8090/swagger-ui/index.html`
* **Contrato JSON Bruto (OpenAPI):** `http://localhost:8090/v3/api-docs`

---

### 1. Cadastro de Usuário

* **Rota:** `POST /v1/auth/register`
* **Segurança:** Pública (não requer token)

#### Corpo da Requisição (`RegisterDTO`)

| Campo | Tipo | Obrigatoriedade e Validação | Descrição / Valores Aceitos |
| :--- | :--- | :--- | :--- |
| `name` | `String` | Obrigatório (`@NotBlank`, `@Size(max = 150)`) | Nome completo do usuário. |
| `email` | `String` | Obrigatório (`@NotBlank`, `@Size(max = 200)`) | E-mail único para login. |
| `password` | `String` | Obrigatório (`@NotBlank`, `@Size(min = 6)`) | Senha de acesso (mínimo de 6 caracteres). |
| `phone` | `String` | Obrigatório (`@NotBlank`, 11 dígitos) | Telefone celular com DDD (somente números, ex.: `"51999999999"`). |
| `qiAffiliation` | `qiAffiliationEnum` | Obrigatório (`@NotNull`) | Vínculo institucional: `STUDENT` (`"Aluno QI"`), `TEACHER` (`"Professor QI"`), `EMPLOYEE` (`"Funcionário QI"`). |
| `qiUnit` | `qiUnitEnum` | Obrigatório (`@NotNull`) | Unidade válida da QI Faculdade e Escola Técnica. |

**Exemplo de Request Body:**
```json
{
  "name": "Matheus G. Issler",
  "email": "matheus.issler@qi.edu.br",
  "password": "senhaSegura123",
  "phone": "51999999999",
  "qiAffiliation": "STUDENT",
  "qiUnit": "CAXIAS_DO_SUL"
}
```

#### Respostas

* **`200 OK`:** Usuário cadastrado com sucesso no banco de dados.
* **`400 Bad Request`:** Falha na validação de campos obrigatórios, tamanho inválido, telefone fora do padrão de 11 dígitos ou valor de enum inexistente.
* **`409 Conflict`:** O endereço de e-mail informado já está cadastrado no sistema.

---

### 2. Autenticação de Usuário (Login)

* **Rota:** `POST /v1/auth/login`
* **Segurança:** Pública (não requer token)

#### Corpo da Requisição (`LoginDTO`)

| Campo | Tipo | Obrigatoriedade e Validação | Descrição |
| :--- | :--- | :--- | :--- |
| `email` | `String` | Obrigatório (`@NotBlank`) | E-mail cadastrado do usuário. |
| `password` | `String` | Obrigatório (`@NotBlank`) | Senha cadastrada do usuário. |

**Exemplo de Request Body:**
```json
{
  "email": "matheus.issler@qi.edu.br",
  "password": "senhaSegura123"
}
```

#### Respostas

* **`200 OK` (`TokenResponse`):** Autenticação bem-sucedida retornando o token JWT para uso nas rotas protegidas:
  ```json
  {
    "token": "<jwt_token>"
  }
  ```
* **`400 Bad Request`:** Campos `email` ou `password` ausentes ou em branco.
* **`401 Unauthorized` / `403 Forbidden`:** Credenciais inválidas (e-mail não encontrado ou senha incorreta).

---

### 3. Listagem de Objetos Encontrados

* **Rota:** `GET /items`
* **Segurança:** Pública (não requer token)

#### Parâmetros de Consulta (Query Parameters)

| Parâmetro | Tipo | Obrigatoriedade | Descrição |
| :--- | :--- | :--- | :--- |
| `category` | `itemCategoryEnum` | Opcional (`required = false`) | Filtra os itens por categoria. Aceita tanto o nome técnico do enum (ex.: `ELECTRONICS`) quanto o rótulo em português (ex.: `Eletrônicos`), de forma *case-insensitive*. |

#### Respostas

* **`200 OK` (`ItemsResponse`):** Retorna a lista de objetos encontrados com a data já formatada em `dd/MM/yyyy` e os dados de contato do usuário que registrou o item:
  ```json
  {
    "items": [
      {
        "id": "uuid",
        "title": "Garrafa Térmica Preta",
        "description": "Encontrada próxima ao laboratório 3",
        "imageUrl": "[https://lxynqwhgtgimobhlhidp.supabase.co/storage/v1/object/public/acheiqi-images/](https://lxynqwhgtgimobhlhidp.supabase.co/storage/v1/object/public/acheiqi-images/)...",
        "location": "Laboratório 3 - 2º andar",
        "date": "08/12/2026",
        "category": "Outro",
        "qiUnit": "Unidade QI",
        "finder": {
          "name": "Nome de quem encontrou",
          "phone": "51999999999",
          "qiAffiliation": "Aluno QI"
        }
      }
    ]
  }
  ```
* **`400 Bad Request`:** O valor informado no parâmetro `category` não corresponde a nenhuma categoria válida de `itemCategoryEnum`.

---

### 4. Publicação de Novo Objeto Encontrado

* **Rota:** `POST /items`
* **Segurança:** **Privada** — Requer cabeçalho HTTP `Authorization: Bearer <token>`

#### Corpo da Requisição (`CreateItemDTO`)

| Campo | Tipo | Obrigatoriedade e Validação | Descrição / Valores Aceitos |
| :--- | :--- | :--- | :--- |
| `title` | `String` | Obrigatório (`@NotBlank`) | Título curto identificando o objeto encontrado. |
| `description` | `String` | Opcional | Detalhes adicionais sobre o estado ou características do item. |
| `category` | `itemCategoryEnum` | Obrigatório (`@NotNull`) | Categoria do objeto: `SCHOOL_SUPPLIES` (`"Materiais Escolares"`), `DOCUMENTS` (`"Documentos"`), `ELECTRONICS` (`"Eletrônicos"`), `CLOTHING` (`"Vestuário"`), `OTHER` (`"Outro"`). |
| `imageBase64` | `String` | Obrigatório (`@NotBlank`) | Fotografia do objeto codificada em string Base64. |
| `location` | `String` | Obrigatório (`@NotBlank`) | Local exato onde o objeto foi encontrado na unidade. |
| `unit` | `qiUnitEnum` | Obrigatório (`@NotNull`) | Unidade da QI onde o objeto está localizado. |

**Exemplo de Request Body:**
```json
{
  "title": "Garrafa Térmica Preta",
  "description": "Encontrada próxima ao laboratório 3",
  "category": "OTHER",
  "imageBase64": "iVBORw0KGgoAAAANSUhEUgAA...",
  "location": "Laboratório 3 - 2º andar",
  "unit": "CAXIAS_DO_SUL"
}
```

#### Respostas

* **`201 Created`:** Objeto registrado com sucesso e imagem hospedada no bucket público do Supabase Storage.
* **`400 Bad Request`:** Campos obrigatórios ausentes/em branco, enum inválido ou falha na decodificação da imagem Base64.
* **`401 Unauthorized` / `403 Forbidden`:** Token JWT ausente no cabeçalho `Authorization`, malformado, inválido ou expirado.

---

### 5. Endpoints de Metadados (Listas de Apoio)

Rotas públicas utilizadas pelo aplicativo mobile para popular dinamicamente os campos de seleção (`Selects`) nos formulários de cadastro e publicação.

* **Segurança:** Pública (não requer token)

| Método | Rota | Descrição | Chave de Retorno |
| :--- | :--- | :--- | :--- |
| `GET` | `/v1/metadata/categories` | Lista todas as categorias de objetos disponíveis. | `categories` |
| `GET` | `/v1/metadata/qi-units` | Lista todas as unidades da QI Faculdade e Escola Técnica. | `qiUnits` |
| `GET` | `/v1/metadata/qi-affiliations` | Lista os vínculos institucionais aceitos no cadastro. | `qiAffiliations` |

#### Respostas (`200 OK`)

Todas as rotas de metadados retornam uma lista padronizada de objetos `OptionResponse` contendo `label` (texto exibido ao usuário) e `value` (identificador técnico esperado pela API):

* **Exemplo — `GET /v1/metadata/categories` (`CategoriesResponse`):**
  ```json
  {
    "categories": [
      { "label": "Materiais Escolares", "value": "SCHOOL_SUPPLIES" },
      { "label": "Documentos", "value": "DOCUMENTS" },
      { "label": "Eletrônicos", "value": "ELECTRONICS" },
      { "label": "Vestuário", "value": "CLOTHING" },
      { "label": "Outro", "value": "OTHER" }
    ]
  }
  ```

* **Exemplo — `GET /v1/metadata/qi-units` (`QiUnitsResponse`):**
  ```json
  {
    "qiUnits": [
      { "label": "Unidade QI", "value": "UNIDADE_QI" }
    ]
  }
  ```

* **Exemplo — `GET /v1/metadata/qi-affiliations` (`QiAffiliationsResponse`):**
  ```json
  {
    "qiAffiliations": [
      { "label": "Aluno QI", "value": "STUDENT" },
      { "label": "Professor QI", "value": "TEACHER" },
      { "label": "Funcionário QI", "value": "EMPLOYEE" }
    ]
  }
  ```

---

## Configuração de Ambiente e Como Executar

### Pré-requisitos

* **Java Development Kit (JDK) 25** instalado e configurado no `PATH`.
* **Maven** (ou wrapper `./mvnw` incluído no repositório).
* **PostgreSQL** em execução localmente na porta **`5432`** com o banco de dados `acheiqi` previamente criado.
* **Conta e Projeto no Supabase** com um bucket público chamado `acheiqi-images` configurado no **Supabase Storage**.

### Variáveis de Ambiente

> [!IMPORTANT]
> Para manter credenciais sensíveis fora do controle de versão, a aplicação lê suas chaves de acesso a partir de variáveis de ambiente do sistema operacional. Defina todas as variáveis abaixo antes de iniciar o servidor:

| Variável de Ambiente | Descrição | Exemplo |
| :--- | :--- | :--- |
| `DATABASE_USERNAME` | Nome de usuário com permissão de acesso ao banco `acheiqi` no PostgreSQL. | `postgres` |
| `DATABASE_PASSWORD` | Senha do usuário do banco de dados PostgreSQL. | `admin123` |
| `JWT_SECRET` | Chave secreta utilizada para assinatura e validação dos tokens JWT. | `minha-chave-secreta-super-segura-256bits` |
| `SUPABASE_SERVICE_KEY` | Chave de serviço (`service_role` ou permissão de escrita) da API do projeto Supabase. | `eyJhbGciOiJIUzI1NiIsInR5cCI6...` |

### Configuração do `application.yaml`

O arquivo `src/main/resources/application.yaml` centraliza a porta do servidor (`8090`), a conexão com o PostgreSQL, a chave JWT e os parâmetros do bucket no Supabase:

```yaml
server:
  port: 8090
spring:
  application:
    name: acheiQI
  datasource:
    url: jdbc:postgresql://localhost:5432/acheiqi
    username: ${DATABASE_USERNAME}
    password: ${DATABASE_PASSWORD}
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
jwt:
  key: ${JWT_SECRET}
supabase:
  url: [https://lxynqwhgtgimobhlhidp.supabase.co](https://lxynqwhgtgimobhlhidp.supabase.co)
  service-key: ${SUPABASE_SERVICE_KEY}
  bucket-name: acheiqi-images
```

### Passo a Passo de Execução

1. **Clone este repositório:**
   ```bash
   git clone [https://github.com/Issler78/achei-qi-api.git](https://github.com/Issler78/achei-qi-api.git)
   cd achei-qi-api
   ```
2. **Crie o banco de dados no PostgreSQL:**
   ```sql
   CREATE DATABASE acheiqi;
   ```
3. **Exporte as variáveis de ambiente** na sua sessão de terminal (ou configure-as na sua IDE, como IntelliJ IDEA):
   ```bash
   export DATABASE_USERNAME=postgres
   export DATABASE_PASSWORD=sua_senha
   export JWT_SECRET=sua_chave_jwt_secreta
   export SUPABASE_SERVICE_KEY=sua_service_key_supabase
   ```
4. **Compile e inicie a aplicação:**
   ```bash
   ./mvnw spring-boot:run
   ```
5. **Verifique a disponibilidade:** A API estará ativa e aguardando requisições em `http://localhost:8090`.

---

## Autores

Projeto idealizado e desenvolvido em conjunto por:

* **Matheus G. Issler** — [@Issler78](https://github.com/Issler78)
* **Pedro Damin** — [@pedrodamin](https://github.com/pedrodamin)
