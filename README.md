# Sistema de Reciclagem

Sistema feito em Java (console) com banco de dados MySQL para ajudar na organização e controle das rotinas de uma empresa de reciclagem, desde o cadastro de clientes e funcionários até o acompanhamento de coletas, triagem e vendas de materiais.

Projeto desenvolvido em equipe para as disciplinas de **Banco de Dados I** e **LPOO (Linguagem de Programação Orientada a Objetos)** do curso de Análise e Desenvolvimento de Sistemas (IFPE - Campus Garanhuns).

## Funcionalidades

- **Login e controle de acesso:** autenticação de administradores e funcionários integrados ao banco, com menus liberados de acordo com o cargo (diretoria, RH, comercial, operacional e administrativo/financeiro).
- **Clientes (PF e PJ):** cadastro, busca por ID, listagem e remoção de clientes pessoa física e pessoa jurídica, com suporte a endereço e múltiplos telefones, além de validação de CPF, CNPJ, e-mail e CEP.
- **Solicitações de retirada:** abertura e consulta de solicitações de coleta de materiais feitas para clientes, com acompanhamento de status.
- **Operações de reciclagem e Ordens de Serviço (OS):** abertura de OS de coleta, recebimento de material de terceiros, triagem no pátio, tratamento dos materiais (lavar/prensar) e geração de OS de venda.
- **Funcionários e cargos:** gestão de cargos, funcionários, endereços, telefones, horários e usuários do sistema.
- **Inicialização do banco:** criação automática das 17 tabelas no MySQL, carga inicial dos cargos e cadastro interativo do primeiro administrador na primeira execução.

## Tecnologias utilizadas

- Java (POO, Collections, Generics, Enums, `java.time`)
- MySQL
- JDBC (`mysql-connector-j`)
- Git e GitHub

## Estrutura do projeto

```text
sistema_reciclagem/
├── lib/                 # Driver JDBC do MySQL
└── src/
    ├── conexao/         # Configuração e conexão com o MySQL
    ├── config/          # Arquivo de exemplo das credenciais do banco
    ├── entities/        # Entidades do domínio e enums de status/tipo
    ├── menu/            # Menus de interação no console e controle por cargo
    ├── repository/      # Camada de acesso ao banco (CRUD e consultas SQL)
    ├── service/         # Regras de negócio e intermediação entre menu e repository
    └── util/            # Validação de dados, leitura de entrada e criação das tabelas
```

## Como rodar o projeto

### Pré-requisitos

- Java (JDK 17 ou superior)
- MySQL Server rodando localmente (ou em servidor acessível)

### Passo a passo

1. Clone o repositório:
   ```bash
   git clone https://github.com/ranielhonorato/sistema_reciclagem.git
   cd sistema_reciclagem
   ```

2. Crie o banco de dados no MySQL (por exemplo, `db_sistema_reciclagem`):
   ```sql
   CREATE DATABASE db_sistema_reciclagem;
   ```

3. Configure a conexão com o banco:
   - Copie o arquivo `src/config/database.properties.exemplo` para `src/config/database.properties` e preencha com sua URL JDBC, usuário e senha.
   - Se o arquivo não existir, o próprio sistema solicita os dados no terminal ao iniciar e salva localmente (o `database.properties` está no `.gitignore`).

4. Compile e execute a classe principal (`menu.MenuPrincipal`):

   **No Windows (PowerShell):**
   ```bash
   javac -encoding UTF-8 -cp "lib/mysql-connector-j-9.7.0.jar" -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
   java -cp "out;lib/mysql-connector-j-9.7.0.jar" menu.MenuPrincipal
   ```

   **No Linux / macOS:**
   ```bash
   javac -encoding UTF-8 -cp "lib/mysql-connector-j-9.7.0.jar" -d out $(find src -name "*.java")
   java -cp "out:lib/mysql-connector-j-9.7.0.jar" menu.MenuPrincipal
   ```

   Você também pode abrir o projeto diretamente no **IntelliJ IDEA** ou **VS Code** (o driver JDBC em `lib/` já vem configurado) e rodar `src/menu/MenuPrincipal.java`.

5. Na primeira execução, as tabelas e os cargos padrão serão criados automaticamente e o sistema pedirá para cadastrar o primeiro usuário administrador.

## Desenvolvido por

- [Raniel Honorato](https://github.com/ranielhonorato)
- [Vinicius Tavares](https://github.com/ViniciusTavaresSD21)
- [Fellipe Siqueira](https://github.com/fellipebsiqueira)
