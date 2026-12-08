package util;

import conexao.ConexaoBanco;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class criarTabelas {
    public static boolean criar() {
        String sqlCriarTabelaCargo = "CREATE TABLE IF NOT EXISTS Cargo ("
            + "idCargo INT AUTO_INCREMENT PRIMARY KEY, "
            + "nomeCargo VARCHAR(100) NOT NULL, "
            + "valorSalario DOUBLE NOT NULL, "
            + "descricao TEXT NOT NULL"
            + ")";

        String sqlCriarTabelaEnderecoFuncionario = "CREATE TABLE IF NOT EXISTS EnderecoFuncionario ("
            + "idEndereco INT AUTO_INCREMENT PRIMARY KEY, "
            + "logradouro TEXT NOT NULL, "
            + "numero TEXT NOT NULL, "
            + "complemento TEXT, "
            + "bairro TEXT NOT NULL, "
            + "cidade TEXT NOT NULL, "
            + "estado TEXT NOT NULL, "
            + "cep TEXT NOT NULL"
            + ")";

        String sqlCriarTabelaHorarios = "CREATE TABLE IF NOT EXISTS Horarios ("
            + "idHorarios INT PRIMARY KEY AUTO_INCREMENT, "
            + "entrada VARCHAR(5), "
            + "saidaAlmoco VARCHAR(5), "
            + "voltaAlmoco VARCHAR(5), "
            + "saida VARCHAR(5)"
            + ")";

        String sqlCriarTabelaFuncionario = "CREATE TABLE IF NOT EXISTS Funcionario ("
            + "idFuncionario INT AUTO_INCREMENT PRIMARY KEY, "
            + "nomeCompleto VARCHAR(100) NOT NULL, "
            + "cpf VARCHAR(11) NOT NULL, "
            + "matricula VARCHAR(10) NOT NULL UNIQUE, "
            + "idEndereco INT NOT NULL, "
            + "idCargo INT NOT NULL, "
            + "CONSTRAINT fk_Funcionario_Cargo FOREIGN KEY (idCargo) REFERENCES Cargo(idCargo), "
            + "CONSTRAINT fk_Funcionario_EnderecoFuncionario FOREIGN KEY (idEndereco) REFERENCES EnderecoFuncionario(idEndereco)"
            + ")";

        String sqlCriarTabelaTelefoneFuncionario = "CREATE TABLE IF NOT EXISTS TelefoneFuncionario ("
            + "idTelefone INT AUTO_INCREMENT PRIMARY KEY, "
            + "numeroTelefone VARCHAR(11) NOT NULL, "
            + "matricula VARCHAR(10) NOT NULL, "
            + "CONSTRAINT fkTelefoneFuncionario_Funcionario FOREIGN KEY (matricula) REFERENCES Funcionario(matricula)"
            + ")";

        String sqlCriarTabelaRegistrosDeHorarios = "CREATE TABLE IF NOT EXISTS RegistrosDeHorarios ("
            + "idRegistroHorario INT AUTO_INCREMENT PRIMARY KEY, "
            + "idFuncionario INT NOT NULL, "
            + "idHorarios INT NOT NULL, "
            + "data VARCHAR(10) NOT NULL, "
            + "CONSTRAINT fk_RegistrosDeHorarios_Funcionario FOREIGN KEY (idFuncionario) REFERENCES Funcionario(idFuncionario), "
            + "CONSTRAINT fk_RegistrosDeHorarios_Horarios FOREIGN KEY (idHorarios) REFERENCES Horarios(idHorarios)"
            + ")";

        String sqlCriarTabelaCliente = "CREATE TABLE IF NOT EXISTS tb_cliente ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "nome VARCHAR(90), "
            + "email VARCHAR(100)"
            + ");";

        String sqlCriarTabelaPessoaJuridica = "CREATE TABLE IF NOT EXISTS tb_pessoa_juridica ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "cnpj VARCHAR(14) NOT NULL, "
            + "cliente_id INT NOT NULL, "
            + "CONSTRAINT fk_pj_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
            + "CONSTRAINT cpnj_unico UNIQUE (cnpj)"
            + ");";

        String sqlCriarTabelaPessoaFisica = "CREATE TABLE IF NOT EXISTS tb_pessoa_fisica ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "data_nascimento DATE NOT NULL, "
            + "cpf VARCHAR(11) NOT NULL, "
            + "cliente_id INT NOT NULL, "
            + "CONSTRAINT fk_pf_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
            + "CONSTRAINT cpf_unico UNIQUE (cpf)"
            + ");";

        String sqlCriarTabelaTelefone = "CREATE TABLE IF NOT EXISTS tb_telefone ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "telefone VARCHAR(11), "
            + "cliente_id INT NOT NULL, "
            + "CONSTRAINT telefone_unico UNIQUE (telefone), "
            + "CONSTRAINT fk_telefone_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
            + ");";

        String sqlCriarTabelaEndereco = "CREATE TABLE IF NOT EXISTS tb_endereco ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "rua VARCHAR(90), "
            + "bairro VARCHAR(90), "
            + "cep VARCHAR(8), "
            + "cliente_id INT NOT NULL, "
            + "CONSTRAINT fk_endereco_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
            + ");";

        String sqlCriarTabelaUsuarios = "CREATE TABLE IF NOT EXISTS Usuarios ("
            + "idUsuario INT AUTO_INCREMENT PRIMARY KEY, "
            + "idFuncionario INT NOT NULL, "
            + "usuario VARCHAR(100) NOT NULL UNIQUE, "
            + "senha TEXT NOT NULL, "
            + "CONSTRAINT fk_Usuarios_Funcionario FOREIGN KEY (idFuncionario) REFERENCES Funcionario(idFuncionario)"
            + ")";

        String sqlCriarTabelaOrdemServico = "CREATE TABLE IF NOT EXISTS tb_ordem_servico ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "cliente_id INT NOT NULL, "
            + "tipo VARCHAR(30) NOT NULL, "
            + "status VARCHAR(30) NOT NULL, "
            + "data_abertura DATE NOT NULL, "
            + "data_conclusao DATE NULL, "
            + "CONSTRAINT fk_os_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id)"
            + ");";

        String sqlCriarTabelaAdmin = "CREATE TABLE IF NOT EXISTS Admin ("
            + "idAdmin INT AUTO_INCREMENT PRIMARY KEY, "
            + "usuario VARCHAR(100) NOT NULL UNIQUE, "
            + "senha TEXT NOT NULL)";

        String sqlCriarTabelaMaterial = "CREATE TABLE IF NOT EXISTS tb_material ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "tipo VARCHAR(60) NOT NULL, "
            + "peso_kg DECIMAL(10, 2) NOT NULL, "
            + "status VARCHAR(30) NOT NULL, "
            + "ordem_servico_entrada_id INT NULL, "
            + "ordem_servico_venda_id INT NULL, "
            + "CONSTRAINT fk_material_os_entrada FOREIGN KEY (ordem_servico_entrada_id) REFERENCES tb_ordem_servico(id), "
            + "CONSTRAINT fk_material_os_venda FOREIGN KEY (ordem_servico_venda_id) REFERENCES tb_ordem_servico(id)"
            + ");";

        String sqlCriarTabelaSolicitacaoRetirada = "CREATE TABLE IF NOT EXISTS tb_solicitacao_retirada ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "cliente_id INT NOT NULL, "
            + "endereco_retirada VARCHAR(255) NOT NULL, "
            + "data_retirada DATE NOT NULL, "
            + "data_abertura DATE NOT NULL, "
            + "status VARCHAR(30) NOT NULL, "
            + "CONSTRAINT fk_solicitacao_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id)"
            + ");";

        String sqlCriarTabelaMaterialSolicitado =
            "CREATE TABLE IF NOT EXISTS tb_solicitacao_retirada_material ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "solicitacao_id INT NOT NULL, "
            + "tipo_material VARCHAR(60) NOT NULL, "
            + "quantidade_kg DECIMAL(10, 2) NOT NULL, "
            + "CONSTRAINT fk_solicitacao_mat FOREIGN KEY (solicitacao_id) REFERENCES tb_solicitacao_retirada(id) ON DELETE CASCADE"
            + ");";

        String sqlInserirCargoDiretorExecutivo =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Diretor Executivo (CEO)', 15000.00, " +
            "'Responsável pela administração geral da empresa, tomando decisões estratégicas, supervisionando os gerentes e definindo os objetivos e metas da organização.')";

        String sqlInserirCargoGerenteGeral =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente Geral', 9000.00, " +
            "'Coordena os setores da empresa, acompanha o desempenho dos funcionários, supervisiona as operações e garante que as atividades estejam funcionando corretamente.')";

        String sqlInserirCargoGerenteRecursosHumanos =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente de Recursos Humanos', 5000.00, " +
            "'Responsável pela gestão de funcionários, contratação, demissão, organização de equipes, controle de pessoal e administração dos processos de RH.')";

        String sqlInserirCargoAssistenteRecursosHumanos =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Assistente de RH', 2300.00, " +
            "'Auxilia no cadastro de funcionários, organização de documentos, atualização de informações pessoais e controle de registros dos colaboradores.')";

        String sqlInserirCargoGerenteComercial =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente Comercial', 6000.00, " +
            "'Responsável por administrar o relacionamento com clientes, negociar contratos, buscar novos parceiros e supervisionar a prestação de serviços.')";

        String sqlInserirCargoAssistenteComercial =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Atendente / Assistente Comercial', 2500.00, " +
            "'Realiza o atendimento aos clientes, cadastra novos clientes, recebe solicitações de coleta, esclarece dúvidas e acompanha pedidos de serviços.')";

        String sqlInserirCargoAnalistaServicosColetas =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Analista de Serviços e Coletas', 3500.00, " +
            "'Analisa as solicitações dos clientes, verifica a viabilidade dos serviços, organiza informações sobre as coletas e gera ordens de serviço para encaminhamento à equipe de logística.')";

        String sqlInserirCargoSupervisorLogistica =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Supervisor de Logística', 4500.00, " +
            "'Organiza as rotas de coleta, distribui as ordens de serviço entre os motoristas, acompanha os prazos e supervisiona as atividades de transporte.')";

        String sqlInserirCargoMotoristaColeta =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Motorista de Coleta', 3000.00, " +
            "'Conduz os veículos da empresa, realiza a coleta de materiais recicláveis nos endereços dos clientes e transporta os resíduos até a unidade de reciclagem.')";

        String sqlInserirCargoAjudanteColeta =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Ajudante de Coleta', 1800.00, " +
            "'Auxilia os motoristas durante as coletas, realizando carregamento, descarregamento, organização e movimentação dos materiais recicláveis.')";

        String sqlInserirCargoGerenteOperacoes =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Gerente de Operações', 6000.00, " +
            "'Administra as atividades da unidade de reciclagem, supervisionando os funcionários, controlando a produtividade e garantindo o funcionamento das operações.')";

        String sqlInserirCargoSupervisorTriagem =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Supervisor de Triagem', 3500.00, " +
            "'Coordena os funcionários responsáveis pela separação dos materiais recicláveis, organiza as equipes e acompanha a qualidade da triagem.')";

        String sqlInserirCargoOperadorMaquinas =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Operador de Máquinas', 2500.00, " +
            "'Opera equipamentos utilizados no processamento dos materiais recicláveis, como prensas, trituradores e máquinas de compactação.')";

        String sqlInserirCargoAuxiliarTriagem =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Auxiliar de Triagem', 1650.00, " +
            "'Realiza a separação manual dos materiais recicláveis, identificando e classificando papel, plástico, vidro, metais e outros resíduos.')";

        String sqlInserirCargoAssistenteAdministrativoFinanceiro =
            "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
            "('Assistente Administrativo e Financeiro', 3000.00, " +
            "'Realiza atividades administrativas e financeiras, incluindo controle de pagamentos, recebimentos, emissão de documentos, organização de registros e apoio à gestão.')";

        Connection conexao = ConexaoBanco.obterConexao();
        if (conexao == null) {
            System.err.println("Não foi possível conectar ao banco para criar as tabelas.");
            return false;
        }

        try (Connection conexaoBanco = conexao;
                Statement comandoSql = conexaoBanco.createStatement()) {
            String[] nomesTabelas = {
                "Cargo", "EnderecoFuncionario", "Horarios", "Funcionario",
                "TelefoneFuncionario", "RegistrosDeHorarios", "Usuarios",
                "tb_cliente", "tb_ordem_servico", "tb_material",
                "tb_solicitacao_retirada", "tb_solicitacao_retirada_material",
                "tb_pessoa_juridica", "tb_pessoa_fisica", "tb_telefone",
                "tb_endereco", "Admin"
            };
            String[] comandosCriacao = {
                sqlCriarTabelaCargo, sqlCriarTabelaEnderecoFuncionario,
                sqlCriarTabelaHorarios, sqlCriarTabelaFuncionario,
                sqlCriarTabelaTelefoneFuncionario, sqlCriarTabelaRegistrosDeHorarios,
                sqlCriarTabelaUsuarios, sqlCriarTabelaCliente, sqlCriarTabelaOrdemServico,
                sqlCriarTabelaMaterial, sqlCriarTabelaSolicitacaoRetirada,
                sqlCriarTabelaMaterialSolicitado, sqlCriarTabelaPessoaJuridica,
                sqlCriarTabelaPessoaFisica, sqlCriarTabelaTelefone,
                sqlCriarTabelaEndereco, sqlCriarTabelaAdmin
            };

            boolean algumaTabelaCriada = false;
            for (int i = 0; i < nomesTabelas.length; i++) {
                if (!tabelaExiste(conexaoBanco, nomesTabelas[i])) {
                    comandoSql.execute(comandosCriacao[i]);
                    algumaTabelaCriada = true;
                }
            }

            if (algumaTabelaCriada) {
                System.out.println("Tabelas que não existiam foram criadas com sucesso.");
            }

            boolean tabelaCargoVazia;
            try (java.sql.ResultSet resultadoConsulta = comandoSql.executeQuery("SELECT COUNT(*) FROM Cargo")) {
                resultadoConsulta.next();
                tabelaCargoVazia = resultadoConsulta.getInt(1) == 0;
            }

            if (tabelaCargoVazia) {
                comandoSql.execute(sqlInserirCargoDiretorExecutivo);
                comandoSql.execute(sqlInserirCargoGerenteGeral);
                comandoSql.execute(sqlInserirCargoGerenteRecursosHumanos);
                comandoSql.execute(sqlInserirCargoAssistenteRecursosHumanos);
                comandoSql.execute(sqlInserirCargoGerenteComercial);
                comandoSql.execute(sqlInserirCargoAssistenteComercial);
                comandoSql.execute(sqlInserirCargoAnalistaServicosColetas);
                comandoSql.execute(sqlInserirCargoSupervisorLogistica);
                comandoSql.execute(sqlInserirCargoMotoristaColeta);
                comandoSql.execute(sqlInserirCargoAjudanteColeta);
                comandoSql.execute(sqlInserirCargoGerenteOperacoes);
                comandoSql.execute(sqlInserirCargoSupervisorTriagem);
                comandoSql.execute(sqlInserirCargoOperadorMaquinas);
                comandoSql.execute(sqlInserirCargoAuxiliarTriagem);
                comandoSql.execute(sqlInserirCargoAssistenteAdministrativoFinanceiro);
                System.out.println("Cargos cadastrados com sucesso!");
            }

            cadastrarAdministradorInicial(conexaoBanco);

            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
            e.printStackTrace();
            return false;
        } catch (IllegalStateException erro) {
            System.err.println("Erro ao criar tabela: " + erro.getMessage());
            return false;
        }
    }

    private static void cadastrarAdministradorInicial(Connection conexaoBanco) throws SQLException {
        boolean tabelaAdminVazia;
        try (Statement consulta = conexaoBanco.createStatement();
                ResultSet resultado = consulta.executeQuery("SELECT COUNT(*) FROM Admin")) {
            resultado.next();
            tabelaAdminVazia = resultado.getInt(1) == 0;
        }

        if (!tabelaAdminVazia) {
            return;
        }

        System.out.println("Nenhum administrador cadastrado. Cadastre o primeiro administrador:");

        String usuario;
        while (true) {
            System.out.print("Usuário do administrador: ");
            usuario = LeitorDadosUtil.sc.nextLine().trim();
            if (!usuario.isBlank()) {
                break;
            }
            System.out.println("O usuário não pode ser vazio.");
        }

        String senha;
        while (true) {
            System.out.print("Senha do administrador: ");
            senha = LeitorDadosUtil.sc.nextLine().trim();
            if (ValidadorDadosUtil.validarSenha(senha)) {
                break;
            }
            System.out.println("A senha deve ter 8 caracteres, letra maiúscula, letra minúscula e número.");
        }

        String sql = "INSERT INTO Admin (usuario, senha) VALUES (?, ?)";
        try (PreparedStatement stmt = conexaoBanco.prepareStatement(sql)) {
            stmt.setString(1, usuario);
            stmt.setString(2, senha);
            stmt.executeUpdate();
            System.out.println("Administrador inicial cadastrado com sucesso.");
        }
    }

    private static boolean tabelaExiste(Connection conexao, String nomeTabela) throws SQLException {
        DatabaseMetaData dadosBanco = conexao.getMetaData();

        try (ResultSet tabelas = dadosBanco.getTables(
                conexao.getCatalog(), null, null, new String[] {"TABLE"})) {
            while (tabelas.next()) {
                if (tabelas.getString("TABLE_NAME").equalsIgnoreCase(nomeTabela)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        try {
            ConexaoBanco.inicializarConfiguracao();
        } catch (IllegalStateException erro) {
            System.err.println("Não foi possível configurar a conexão com o banco: " + erro.getMessage());
            return;
        }

        criar();
    }
}
