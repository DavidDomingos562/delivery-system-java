# Delivery System Java

Sistema de delivery de comida desenvolvido em **Java**, executado pelo console e integrado a um banco de dados **MySQL**.

O projeto simula o fluxo básico de uma aplicação de delivery, permitindo o gerenciamento de usuários, restaurantes, comidas, carrinhos e pedidos, com persistência de dados em banco de dados.

> Projeto desenvolvido para praticar Programação Orientada a Objetos, JDBC, SQL, Docker, arquitetura em camadas e organização de código.

---

## Funcionalidades

### 👤 Usuários
- Cadastro de usuários.
- Atualização de dados.
- Exclusão de usuários.
- Listagem de usuários.
- Busca por e-mail.
- Autenticação de usuários (login).
- Atualização de senha.
- Criptografia de senhas utilizando BCrypt.

### 🏪 Restaurantes
- Cadastro de restaurantes.
- Atualização de informações.
- Exclusão de restaurantes.
- Listagem de restaurantes.
- Busca por nome.
- Categorias disponíveis:
  - `PIZZARIA`
  - `HAMBUERGUERIA`
  - `SORVETERIA`
  - `PASTELARIA`
  - `GERAL`

### 🍕 Cardápio
- Cadastro de comidas.
- Atualização de informações.
- Exclusão de comidas.
- Listagem de comidas.
- Busca por ID.
- Busca por nome.
- Associação das comidas aos restaurantes.

### 🛒 Carrinho
- Adicionar comidas com quantidade.
- Remover itens.
- Calcular o valor total.
- Armazenar informações dos itens do pedido.

### 📦 Pedidos
- Criação de pedidos.
- Associação do pedido a um usuário e restaurante.
- Persistência dos itens do pedido.
- Armazenamento do preço unitário e quantidade de cada item.
- Consulta de pedidos.
- Consulta de pedidos associados a um restaurante.
- Atualização do status.
- Exclusão de pedidos.

**Status disponíveis:**

- `PENDENTE`
- `CONFIRMADO`
- `EM_PREPARACAO`
- `SAIU_PARA_ENTREGA`
- `ENTREGUE`
- `CANCELADO`

---

## 🛠️ Tecnologias utilizadas

- **Java 21** — Linguagem principal.
- **Maven** — Gerenciamento de dependências.
- **JDBC** — Comunicação entre Java e banco de dados.
- **MySQL** — Banco de dados relacional.
- **Docker** — Gerenciamento do ambiente do banco de dados.
- **Lombok** — Redução de código repetitivo.
- **Log4j2** — Sistema de logs.
- **jBCrypt** — Hash de senhas.

---

## 🗂️ Estrutura do projeto

```text
SystemFood/
├── docker-compose.yml
├── pom.xml
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   └── br/com/dio/
        │       ├── Main.java
        │       ├── conn/
        │       │   └── Conexao.java
        │       ├── domain/
        │       │   ├── Carrinho.java
        │       │   ├── Comida.java
        │       │   ├── ItemPedido.java
        │       │   ├── Pedido.java
        │       │   ├── Restaurante.java
        │       │   ├── Usuario.java
        │       │   └── enums/
        │       │       ├── Categoria.java
        │       │       └── StatusPedido.java
        │       ├── repostirory/
        │       │   ├── ComidaRepository.java
        │       │   ├── PedidoRepository.java
        │       │   ├── RestauranteRepository.java
        │       │   └── UsuarioRepository.java
        │       └── services/
        │           ├── ComidaService.java
        │           ├── PedidoServices.java
        │           ├── RestauranteServices.java
        │           └── UserServices.java
        └── resources/
            └── log4j2.xml
```

---

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura dividida em camadas, buscando separar as responsabilidades da aplicação.

| Camada | Responsabilidade |
|---|---|
| `domain` | Representação das entidades e objetos de domínio. |
| `repostirory` | Acesso ao banco de dados e operações de persistência utilizando JDBC. |
| `services` | Validações e regras de negócio da aplicação. |
| `conn` | Gerenciamento da conexão com o banco de dados. |

### Conceitos aplicados

- **Programação Orientada a Objetos:** encapsulamento, abstração e organização das entidades.
- **Injeção de dependência:** utilização de construtores para fornecer as dependências aos serviços.
- **JDBC:** utilização de `Connection`, `PreparedStatement` e `ResultSet`.
- **PreparedStatement:** execução de consultas parametrizadas.
- **Transações SQL:** utilização de `commit` e `rollback` para operações relacionadas a pedidos.
- **Generated Keys:** recuperação dos IDs gerados automaticamente pelo banco de dados.
- **Batch Processing:** inserção de múltiplos itens de pedido.
- **JOINs:** relacionamento e recuperação de informações de diferentes tabelas.
- **Enums:** representação dos status dos pedidos e categorias dos restaurantes.
- **Lombok:** redução de código repetitivo.
- **BCrypt:** armazenamento de senhas utilizando hash.

---

## ⚙️ Como executar

### Pré-requisitos

- JDK 21 ou superior.
- Maven.
- Docker e Docker Compose.
- IntelliJ IDEA ou outra IDE Java.

### 1. Clone o repositório

```bash
git clone https://github.com/DavidDomingos562/SystemFood.git

cd SystemFood
```

### 2. Configure as variáveis de ambiente

Crie um arquivo `.env` na raiz do projeto com as seguintes variáveis:

```env
MYSQL_ROOT_PASSWORD=sua_senha_root
MYSQL_DATABASE=systemFood
MYSQL_USER=seu_usuario
MYSQL_PASSWORD=sua_senha

DB_URL=jdbc:mysql://localhost:3308/systemFood
DB_USER=seu_usuario
DB_PASSWORD=sua_senha
```

As variáveis `DB_URL`, `DB_USER` e `DB_PASSWORD` são utilizadas pela classe `Conexao` para estabelecer a conexão JDBC.

**Importante:** o arquivo `.env` está incluído no `.gitignore`. Não publique suas credenciais no GitHub.

### 3. Inicie o banco de dados

Na raiz do projeto, execute:

```bash
docker compose up -d
```

O Docker iniciará o container MySQL, disponibilizando a conexão pela porta `3308` da máquina local.

### 4. Configure o banco de dados

Certifique-se de que o banco `systemFood` e suas tabelas estejam criados antes de executar a aplicação.

### 5. Execute a aplicação

Abra o projeto no IntelliJ IDEA, aguarde o Maven carregar as dependências e execute:

```text
br.com.dio.Main
```

---

## 📚 Banco de dados

A aplicação utiliza MySQL para armazenar as informações de:

- Usuários.
- Restaurantes.
- Comidas.
- Pedidos.
- Itens dos pedidos.

A comunicação com o banco é realizada por meio de JDBC, utilizando repositórios responsáveis pelas operações de persistência.

---

## 🚧 Próximos passos

- [ ] Implementar testes unitários com JUnit.
- [ ] Melhorar o tratamento e a propagação de exceções.
- [ ] Aprimorar as regras de transição dos status dos pedidos.
- [ ] Implementar um menu interativo no console.
- [ ] Melhorar a documentação e automatizar a criação do banco de dados.
- [ ] Desenvolver uma API REST utilizando Spring Boot.

---

## 👨‍💻 Autor

**David Domingos**

[GitHub](https://github.com/DavidDomingos562)
