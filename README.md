'''# Guia Completo: Sistema de Nota Fiscal com Java, MySQL e Arquitetura MVC + DAO

Este documento detalha o passo a passo para desenvolver um sistema de nota fiscal, utilizando Java e MySQL. O projeto é estruturado com base na arquitetura **MVC (Model-View-Controller)**, com uma camada de **Persistência** e o padrão **DAO (Data Access Object)**, conforme solicitado. O guia foi elaborado a partir do Modelo Entidade-Relacionamento (MER) Lógico fornecido.

## 1. Visão Geral da Arquitetura

A arquitetura escolhida organiza o projeto em camadas distintas, promovendo a separação de responsabilidades, o que facilita a manutenção e a evolução do sistema.

-   **Model**: Representa os dados e a lógica de negócio. São as classes que mapeiam as tabelas do banco de dados (ex: `ClienteModel`, `ProdutoModel`).
-   **View**: É a camada de apresentação, responsável pela interface com o usuário (UI). Neste exemplo, utilizamos a biblioteca `javax.swing` para criar uma interface gráfica simples.
-   **Controller**: Atua como intermediário entre o `Model` e a `View`. Ele recebe as ações do usuário (vindas da `View`), aciona as atualizações no `Model` e na camada de `Persistencia`, e atualiza a `View` com os novos dados.
-   **DAO (Data Access Object)**: Fornece uma interface para a fonte de dados. A classe `ConexaoMySql.java` é um exemplo, centralizando a lógica de conexão com o banco de dados MySQL.
-   **Persistência**: Camada que contém a lógica de acesso e manipulação dos dados no banco de dados, utilizando as `Procedures` (Stored Procedures) através de `CallableStatement` e consultas `SELECT` com `PreparedStatement`.

## 2. Configuração do Banco de Dados

O primeiro passo é configurar o banco de dados MySQL. O script SQL fornecido (`sql/script_notafiscal.sql`) automatiza a criação do banco, das tabelas e das `procedures` necessárias.

### 2.1. Script SQL

O script contém as seguintes seções:

1.  **Criação do Banco de Dados**: `CREATE DATABASE bd_notafiscal;`
2.  **Criação das Tabelas**: `CLIENTE_01`, `PRODUTO_03`, `PEDIDO_02`, e `ITEM_04`, baseadas no MER Lógico.
3.  **Criação das Procedures**: `PROC_INS_*`, `PROC_ALT_*`, `PROC_REM_*` para cada tabela, responsáveis pelas operações de Inserir, Alterar e Remover.
4.  **Dados de Teste**: Inserção de registros iniciais para facilitar a verificação do sistema.

**Para executar o script:**

1.  Certifique-se de que o MySQL Server está instalado e em execução.
2.  Abra um cliente MySQL (como o MySQL Workbench ou o terminal).
3.  Execute o conteúdo do arquivo `sql/script_notafiscal.sql`.

**Importante**: Lembre-se de alterar a senha do usuário `root` no arquivo `Pck_DAO/ConexaoMySql.java` e nas classes de persistência para a senha que você utiliza no seu ambiente MySQL. No código, a senha está como `"sua_senha_aqui"`.

```java
private static final String senha = "sua_senha_aqui";
```

## 3. Estrutura do Projeto Java

O projeto Java está organizado em pacotes que refletem a arquitetura MVC + DAO.

```
/NotaFiscal_MVC_DAO
|-- src
|   |-- Pck_Control
|   |   |-- ClienteControl.java
|   |   `-- ProdutoControl.java
|   |-- Pck_DAO
|   |   `-- ConexaoMySql.java
|   |-- Pck_Model
|   |   |-- ClienteModel.java
|   |   |-- ItemModel.java
|   |   |-- PedidoModel.java
|   |   `-- ProdutoModel.java
|   |-- Pck_Persistencia
|   |   |-- ClientePersistencia.java
|   |   |-- ItemPersistencia.java
|   |   |-- PedidoPersistencia.java
|   |   `-- ProdutoPersistencia.java
|   `-- Pck_View
|       `-- ClienteView.java
|-- sql
|   `-- script_notafiscal.sql
|-- mysql-connector-j-8.0.33.jar
`-- README.md
```

### 3.1. Camada Model (`Pck_Model`)

Contém as classes que representam as entidades do sistema. Cada classe possui atributos que correspondem às colunas das tabelas e os respectivos métodos `getters` e `setters`.

-   `ClienteModel.java`
-   `ProdutoModel.java`
-   `PedidoModel.java`
-   `ItemModel.java`

### 3.2. Camada DAO (`Pck_DAO`)

Responsável pela comunicação com o banco de dados.

-   `ConexaoMySql.java`: Centraliza a obtenção e o fechamento da conexão com o MySQL, utilizando o driver JDBC.

### 3.3. Camada de Persistência (`Pck_Persistencia`)

Implementa a lógica para manipular os dados no banco. Cada classe de persistência utiliza `CallableStatement` para executar as `procedures` de `INSERT`, `UPDATE` e `DELETE`, e `PreparedStatement` para as consultas `SELECT`.

-   `ClientePersistencia.java`: Contém métodos como `inserirCliente()`, `alterarCliente()`, `removerCliente()` e `consultarClientes()`.
-   As demais classes (`ProdutoPersistencia`, `PedidoPersistencia`, `ItemPersistencia`) seguem a mesma estrutura.

### 3.4. Camada de Controle (`Pck_Control`)

Orquestra o fluxo de dados entre a `View` e a `Persistencia`.

-   `ClienteControl.java`: Recebe os dados da `ClienteView`, instancia o `ClienteModel` e chama os métodos da `ClientePersistencia` para realizar as operações.

### 3.5. Camada de Visualização (`Pck_View`)

Interface gráfica (GUI) para interação com o usuário.

-   `ClienteView.java`: Um exemplo de tela para o cadastro de clientes, construída com `javax.swing`. Ela captura os dados inseridos pelo usuário e aciona os métodos correspondentes na classe `ClienteControl`.

## 4. Compilando e Executando o Projeto

Para compilar e executar o projeto, você precisará do JDK (Java Development Kit) instalado e configurado no seu ambiente.

### 4.1. Dependência: MySQL Connector/J

O projeto necessita do driver JDBC para MySQL. O arquivo `mysql-connector-j-8.0.33.jar` já está incluído na raiz do projeto. Você deve adicioná-lo ao `classpath` durante a compilação e execução.

### 4.2. Compilação via Linha de Comando

1.  Abra o terminal ou prompt de comando.
2.  Navegue até o diretório `src` do projeto.
3.  Execute o comando de compilação, incluindo o conector MySQL no classpath:

    **No Linux/macOS:**
    ```bash
    javac -cp ../mysql-connector-j-8.0.33.jar:. $(find . -name "*.java")
    ```

    **No Windows:**
    ```batch
    javac -cp "..\mysql-connector-j-8.0.33.jar;." Pck_View\ClienteView.java Pck_Control\ClienteControl.java Pck_Persistencia\ClientePersistencia.java Pck_Model\ClienteModel.java Pck_DAO\ConexaoMySql.java
    ```
    *(Nota: No Windows, pode ser necessário compilar os arquivos em uma ordem que respeite as dependências ou listar todos eles.)*

### 4.3. Execução via Linha de Comando

Após a compilação bem-sucedida, ainda no diretório `src`, execute a classe principal (`ClienteView`, que contém o método `main`):

**No Linux/macOS:**
```bash
java -cp ../mysql-connector-j-8.0.33.jar:. Pck_View.ClienteView
```

**No Windows:**
```batch
java -cp "..\mysql-connector-j-8.0.33.jar;." Pck_View.ClienteView
```

Isso iniciará a aplicação, e a janela de gerenciamento de clientes será exibida.

### 4.4. Utilizando uma IDE (Eclipse, IntelliJ, etc.)

1.  Crie um novo projeto Java na sua IDE.
2.  Copie os pacotes (`Pck_*`) para o diretório `src` do seu projeto.
3.  Adicione o arquivo `mysql-connector-j-8.0.33.jar` às bibliotecas do projeto (geralmente em "Project Structure" -> "Libraries" ou "Build Path").
4.  Execute a classe `Pck_View.ClienteView.java` diretamente pela IDE.

## 5. Próximos Passos

Este guia e o código-fonte fornecem a base completa para a entidade `Cliente`. Para completar o sistema, você deve seguir a mesma estrutura e lógica para as demais entidades:

1.  **Produto**: Criar `ProdutoControl` e `ProdutoView`.
2.  **Pedido**: Criar `PedidoControl`, `PedidoPersistencia` e `PedidoView`.
3.  **Item**: Criar `ItemControl`, `ItemPersistencia` e uma forma de adicioná-los na `PedidoView`.

Este projeto serve como um exemplo robusto e didático da aplicação da arquitetura MVC com persistência de dados em Java, fornecendo uma base sólida para o desenvolvimento de sistemas desktop mais complexos.
'''
