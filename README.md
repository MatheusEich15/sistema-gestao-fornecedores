# Sistema de Gestão de Fornecedores

Sistema de gerenciamento de fornecedores e equipamentos desenvolvido em Java com JDBC e MySQL. O projeto permite o controle total de fornecedores e o vínculo de equipamentos específicos a cada fornecedor, utilizando o padrão DAO (Data Access Object).

## Funcionalidades

- **Gerenciamento de Fornecedores**:
  - Cadastro de novos fornecedores (Nome, CNPJ).
  - Listagem de todos os fornecedores cadastrados.
  - Edição de informações de fornecedores existentes.
  - Exclusão de fornecedores (com validação de integridade).
- **Gerenciamento de Equipamentos**:
  - Cadastro de equipamentos vinculados a um fornecedor (Nome, Número de Série).
  - Listagem detalhada de equipamentos por fornecedor.
  - Atualização de dados de equipamentos.
  - Remoção de equipamentos do sistema.
- **Relatórios e Consultas**:
  - Consulta de equipamentos por fornecedor específico.
  - Interface via terminal (CLI) intuitiva e organizada por menus.

## Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 22 |
| JDBC | (padrão Java SE) |
| MySQL | 8.x |
| Maven | 3.x |
| MySQL Connector/J | 8.0.33 |

## Estrutura do Banco de Dados

```sql
Fornecedor   -- id, nome, cnpj (UNIQUE)
Equipamento  -- id, nome, numero_serie (UNIQUE), fornecedor_id (FK)
```

## Estrutura do Projeto

```
sistema-gestao-fornecedores/
├── sql/
│   └── schema.sql              # Script de criação do banco de dados
├── src/
│   └── main/java/br/com/gestaoFornecedores/
│       ├── Main.java           # Ponto de entrada e menu interativo
│       ├── dao/                # Camada de acesso ao banco (JDBC)
│       │   ├── EquipamentoDAO.java
│       │   └── FornecedorDAO.java
│       ├── model/              # Entidades do domínio
│       │   ├── Equipamento.java
│       │   └── Fornecedor.java
│       └── util/
│           └── Conexao.java    # Fábrica de conexões JDBC
└── pom.xml
```

## Como Executar

### Pré-requisitos

- Java 22+
- MySQL 8.x em execução
- Maven 3.x

### 1. Criar o banco de dados

Execute o script SQL no seu cliente MySQL (MySQL Workbench, DBeaver, terminal, etc.):

```bash
mysql -u root -p < sql/schema.sql
```

### 2. Configurar a conexão

Edite o arquivo `src/main/java/br/com/gestaoFornecedores/util/Conexao.java` e altere as variáveis conforme seu ambiente (URL, USER, PASSWORD).

### 3. Executar o projeto

```bash
mvn compile exec:java -Dexec.mainClass="br.com.gestaoFornecedores.Main"
```

Ou abra o projeto no IntelliJ IDEA e execute a classe `Main` diretamente.

## Licença

Projeto de fins educacionais — sem licença definida.
