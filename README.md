
# Leroy Localiza

> Menos tempo procurando, mais tempo realizando seus projetos.

## Sobre o Projeto

O Leroy Localiza é uma solução desenvolvida para o Challenge 2026
de Engenharia de Software da FIAP, em parceria com a Leroy Merlin.

O projeto tem como objetivo melhorar a experiência de compra dos
clientes dentro das lojas físicas, facilitando a localização de
produtos e proporcionando maior autonomia durante a jornada de compra.

A plataforma permite consultar produtos, verificar sua disponibilidade,
visualizar preços e identificar sua localização dentro de diferentes
filiais da Leroy Merlin.

## Problema

Devido ao tamanho das lojas e à grande variedade de produtos,
os clientes frequentemente enfrentam dificuldades para encontrar
os itens desejados.

Essa situação pode gerar:

- Perda de tempo durante as compras;
- Dependência dos vendedores;
- Sobrecarga dos funcionários;
- Frustração dos consumidores;
- Possível abandono de compras.

## Solução

O Leroy Localiza oferece uma plataforma digital que permite ao
cliente selecionar uma filial, pesquisar produtos e identificar
sua localização exata dentro da loja.

A solução também disponibiliza funcionalidades de gerenciamento
de produtos, categorias, filiais, localizações e estoques,
permitindo a manutenção centralizada das informações.

## Funcionalidades

### Área do Cliente

- Seleção de filiais;
- Pesquisa de produtos;
- Consulta de categorias;
- Visualização de preços;
- Consulta de disponibilidade em estoque;
- Localização por corredor e prateleira.

### Área Administrativa

- Gerenciamento de produtos;
- Gerenciamento de categorias;
- Gerenciamento de filiais;
- Gerenciamento de localizações;
- Gerenciamento de estoques;
- Operações de cadastro, consulta, atualização e exclusão.

## Tecnologias Utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Desenvolvimento do back-end |
| Maven | Gerenciamento de dependências |
| Jersey / Jakarta REST | Desenvolvimento da API REST |
| Grizzly | Servidor HTTP |
| JDBC | Comunicação com o banco de dados |
| Oracle Database | Persistência dos dados |
| Docker | Containerização da aplicação |
| Render | Hospedagem do back-end |
| Vercel | Hospedagem do front-end |
| Git e GitHub | Versionamento de código |

## Arquitetura da Solução

A aplicação utiliza uma arquitetura em camadas, proporcionando
organização, separação de responsabilidades e facilidade de manutenção.

```mermaid
flowchart TD
    A[Front-end - Vercel] -->|HTTPS / JSON| B[API REST - Render]
    subgraph Backend Java
        B --> C[Resource]
        C --> D[DAO]
        D --> E[ConnectionFactory]
    end
    E -->|JDBC| F[(Oracle Database)]
```

## Estrutura do Back-end

```text
Leroy_Merlin/
├── src/
│   └── main/
│       └── java/
│           └── br/com/leroymerlin/
│               ├── dao/
│               ├── factory/
│               ├── model/
│               ├── resource/
│               ├── Main.java
│               └── MyResource.java
├── pom.xml
├── Dockerfile
├── .gitignore
└── .dockerignore
```

### Responsabilidade das Camadas

| Camada | Responsabilidade |
|---|---|
| Model | Representação das entidades |
| DAO | Operações e consultas SQL |
| Factory | Gerenciamento da conexão JDBC |
| Resource | Disponibilização dos endpoints REST |

## Banco de Dados

O banco de dados foi desenvolvido utilizando Oracle Database,
com uma estrutura relacional que permite o gerenciamento de
produtos em diferentes filiais.

### Entidades

- TB_LM_FILIAL
- TB_LM_CATEGORIA
- TB_LM_PRODUTO
- TB_LM_LOCALIZACAO
- TB_LM_PRODUTO_ESTOQUE

### Diagrama Entidade-Relacionamento

```mermaid
erDiagram
    TB_LM_CATEGORIA ||--o{ TB_LM_PRODUTO : classifica
    TB_LM_FILIAL ||--o{ TB_LM_LOCALIZACAO : possui
    TB_LM_PRODUTO ||--o{ TB_LM_PRODUTO_ESTOQUE : disponibiliza
    TB_LM_LOCALIZACAO ||--o{ TB_LM_PRODUTO_ESTOQUE : armazena
```

O modelo utiliza chaves primárias, chaves estrangeiras,
constraints e sequences para garantir a integridade dos dados.

## API REST

### URL Base

https://challenge-leroy-merlin.onrender.com

### Principais Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| GET | /filiais | Listar filiais |
| GET | /categorias | Listar categorias |
| GET | /produtos | Listar produtos |
| GET | /localizacoes | Listar localizações |
| GET | /estoques | Listar estoques |
| GET | /filiais/{id}/produtos | Consultar produtos por filial |

Todas as cinco entidades possuem operações CRUD,
utilizando os métodos HTTP GET, POST, PUT e DELETE.

### Exemplo de Consulta

GET /produtos

### Segurança

As operações administrativas são protegidas por uma API Key,
enviada através do header `X-Admin-Key`.

As credenciais do banco de dados são armazenadas em variáveis
de ambiente, evitando sua exposição no código-fonte.

A comunicação entre o front-end e o back-end utiliza uma
configuração de CORS para permitir a origem autorizada.

## Executando o Projeto Localmente

### Pré-requisitos

- Java 21
- Maven
- Docker (opcional)
- Acesso ao Oracle Database

### Clonar o Repositório

```bash
git clone https://github.com/felipepizzinato/Challenge_Leroy_Merlin.git

cd Challenge_Leroy_Merlin/Leroy_Merlin
```

### Variáveis de Ambiente

Configure as seguintes variáveis no ambiente de execução:

| Variável | Descrição |
|---|---|
| DB_USER | Usuário do Oracle |
| DB_PASS | Senha do Oracle |
| PORT | Porta da aplicação |
| ADMIN_API_KEY | Chave administrativa |
| CORS_ORIGIN | Origem autorizada do front-end |

### Compilar a Aplicação

```bash
mvn clean package -DskipTests
```

### Executar o Back-end

```bash
java -jar target/leroymerlin.jar
```

A API estará disponível em:

http://localhost:8080

## Executando com Docker

### Construir a Imagem

```bash
docker build -t leroymerlin-api .
```

### Executar o Container

Crie um arquivo `.env` com as variáveis de ambiente necessárias
e execute:

```bash
docker run -d --name leroymerlin-backend -p 8080:8080 --env-file .env leroymerlin-api
```

Nunca publique o arquivo `.env` contendo credenciais no GitHub.

## Deploy

| Componente | Plataforma |
|---|---|
| Front-end | Vercel |
| Back-end | Render |
| Banco de dados | Oracle FIAP |
| Repositório | GitHub |

O back-end é hospedado no Render utilizando Docker e integração
com o repositório GitHub, permitindo automatizar novas publicações.

### Links de Acesso

- Back-end: https://challenge-leroy-merlin.onrender.com
- Front-end: https://leroy-localiza.vercel.app/

## Benefícios Esperados

### Para os Clientes

- Maior autonomia durante as compras;
- Redução do tempo de procura por produtos;
- Maior praticidade e facilidade de navegação;
- Melhoria da experiência de compra.

### Para a Leroy Merlin

- Redução da sobrecarga dos vendedores;
- Melhor organização das informações;
- Maior disponibilidade para atendimentos especializados;
- Potencial redução do abandono de compras;
- Potencial aumento da conversão de vendas.

## Melhorias Futuras

- Integração com sistemas reais de estoque;
- Mapas interativos das lojas;
- Geração de rotas entre corredores;
- Listas de compras personalizadas;
- Recomendações de produtos utilizando LLMs;
- Autenticação individual de funcionários;
- Indicadores de utilização da plataforma.

## Contexto Acadêmico

| Informação | Descrição |
|---|---|
| Instituição | FIAP |
| Curso | Engenharia de Software |
| Ano | 2026 |
| Projeto | Challenge Leroy Merlin |
| Empresa parceira | Leroy Merlin |

## Integrantes

| Nome | RM |
|---|---|
| Felipe Pizzinato Bigatto Garcia | rm573557 |
| Henrique Pecora Vieira de Souza | rm571402 |

---

Projeto desenvolvido para fins acadêmicos, sem vínculo comercial
com a marca Leroy Merlin.

**Leroy Localiza — Menos tempo procurando, mais tempo realizando seus projetos.**
