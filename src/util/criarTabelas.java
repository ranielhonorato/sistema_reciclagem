package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class criarTabelas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String url = "jdbc:mysql://127.0.0.1:3306/teste?user=root";

        System.out.print("Usuario: ");
        String usuario = input.next();

        System.out.print("Senha: ");
        String senha = input.next();
            
        String sqlCargo = "CREATE TABLE IF NOT EXISTS Cargo ("
                + "idCargo INT AUTO_INCREMENT PRIMARY KEY, "
                + "nomeCargo VARCHAR(100) NOT NULL, "
                + "valorSalario DOUBLE NOT NULL, "
                + "descricao TEXT NOT NULL"
                + ")";

        String sqlEnderecoFuncionario = "CREATE TABLE IF NOT EXISTS EnderecoFuncionario ("
                    + "idEndereco INT AUTO_INCREMENT PRIMARY KEY, "
                    + "logradouro TEXT NOT NULL, "
                    + "numero TEXT NOT NULL, "
                    + "complemento TEXT, "
                    + "bairro TEXT NOT NULL, "
                    + "cidade TEXT NOT NULL, "
                    + "estado TEXT NOT NULL, "
                    + "cep TEXT NOT NULL"
                    + ")";

        String sqlHorarios = "CREATE TABLE IF NOT EXISTS Horarios ("
                    + "idHorarios INT PRIMARY KEY AUTO_INCREMENT, "
                    + "entrada VARCHAR(5), "
                    + "saidaAlmoco VARCHAR(5), "
                    + "voltaAlmoco VARCHAR(5), "
                    + "saida VARCHAR(5)"
                    + ")";

        String sqlFuncionario = "CREATE TABLE IF NOT EXISTS Funcionario ("
                    + "idFuncionario INT AUTO_INCREMENT PRIMARY KEY, "
                    + "nomeCompleto VARCHAR(100) NOT NULL, "
                    + "cpf VARCHAR(11) NOT NULL, "
                    + "matricula VARCHAR(10) NOT NULL UNIQUE, "
                    + "idEndereco INT NOT NULL, "
                    + "idCargo INT NOT NULL, "
                    + "CONSTRAINT fk_Funcionario_Cargo FOREIGN KEY (idCargo) REFERENCES Cargo(idCargo), "
                    + "CONSTRAINT fk_Funcionario_EnderecoFuncionario FOREIGN KEY (idEndereco) REFERENCES EnderecoFuncionario(idEndereco)"
                    + ")";

        String sqlTelefoneFuncionario = "CREATE TABLE IF NOT EXISTS TelefoneFuncionario ("
                    + "idTelefone INT AUTO_INCREMENT PRIMARY KEY, "
                    + "numeroTelefone VARCHAR(11) NOT NULL, "
                    + "matricula VARCHAR(10) NOT NULL, "
                    + "CONSTRAINT fkTelefoneFuncionario_Funcionario FOREIGN KEY (matricula) REFERENCES Funcionario(matricula)"
                    + ")";

        String sqlRegistrosDeHorarios = "CREATE TABLE IF NOT EXISTS RegistrosDeHorarios ("
                    + "idRegistroHorario INT AUTO_INCREMENT PRIMARY KEY, "
                    + "idFuncionario INT NOT NULL, "
                    + "idHorarios INT NOT NULL, "
                    + "data VARCHAR(10) NOT NULL, "
                    + "CONSTRAINT fk_RegistrosDeHorarios_Funcionario FOREIGN KEY (idFuncionario) REFERENCES Funcionario(idFuncionario), "
                    + "CONSTRAINT fk_RegistrosDeHorarios_Horarios FOREIGN KEY (idHorarios) REFERENCES Horarios(idHorarios)"
                    + ")";

        String sqlCliente = "CREATE TABLE IF NOT EXISTS tb_cliente ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "nome VARCHAR(90), "
                + "email VARCHAR(100)"
                + ");";

        String sqlPessoaJuridica = "CREATE TABLE IF NOT EXISTS tb_pessoa_juridica ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "cnpj VARCHAR(14) NOT NULL, "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_pj_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
                + "CONSTRAINT cpnj_unico UNIQUE (cnpj)"
                + ");";

        String sqlPessoaFisica = "CREATE TABLE IF NOT EXISTS tb_pessoa_fisica ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "data_nascimento DATE NOT NULL, "
                + "cpf VARCHAR(11) NOT NULL, "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_pf_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
                + "CONSTRAINT cpf_unico UNIQUE (cpf)"
                + ");";

        String sqlTelefone = "CREATE TABLE IF NOT EXISTS tb_telefone ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "telefone VARCHAR(11), "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT telefone_unico UNIQUE (telefone), "
                + "CONSTRAINT fk_telefone_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
                + ");";

        String sqlEndereco = "CREATE TABLE IF NOT EXISTS tb_endereco ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "rua VARCHAR(90), "
                + "bairro VARCHAR(90), "
                + "cep VARCHAR(8), "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_endereco_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
                + ");";

        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS Usuarios ("
                    + "idUsuario INT AUTO_INCREMENT PRIMARY KEY, "
                    + "idFuncionario INT NOT NULL, "
                    + "usuario VARCHAR(100) NOT NULL UNIQUE, "
                    + "senha TEXT NOT NULL, "
                    + "CONSTRAINT fk_Usuarios_Funcionario FOREIGN KEY (idFuncionario) REFERENCES Funcionario(idFuncionario)"
                    + ")";

        String sqlAdmin = "CREATE TABLE IF NOT EXISTS Admin ("
                    + "idAdmin INT AUTO_INCREMENT PRIMARY KEY, "
                    + "usuario VARCHAR(100) NOT NULL UNIQUE, "
                    + "senha TEXT NOT NULL)";

        
                    
       
String sql1 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Diretor Executivo (CEO)', 15000.00, " +
    "'Responsável pela administração geral da empresa, tomando decisões estratégicas, supervisionando os gerentes e definindo os objetivos e metas da organização.')";

String sql2 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Gerente Geral', 9000.00, " +
    "'Coordena os setores da empresa, acompanha o desempenho dos funcionários, supervisiona as operações e garante que as atividades estejam funcionando corretamente.')";

String sql3 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Gerente de Recursos Humanos', 5000.00, " +
    "'Responsável pela gestão de funcionários, contratação, demissão, organização de equipes, controle de pessoal e administração dos processos de RH.')";

String sql4 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Assistente de RH', 2300.00, " +
    "'Auxilia no cadastro de funcionários, organização de documentos, atualização de informações pessoais e controle de registros dos colaboradores.')";

String sql5 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Gerente Comercial', 6000.00, " +
    "'Responsável por administrar o relacionamento com clientes, negociar contratos, buscar novos parceiros e supervisionar a prestação de serviços.')";

String sql6 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Atendente / Assistente Comercial', 2500.00, " +
    "'Realiza o atendimento aos clientes, cadastra novos clientes, recebe solicitações de coleta, esclarece dúvidas e acompanha pedidos de serviços.')";

String sql7 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Analista de Serviços e Coletas', 3500.00, " +
    "'Analisa as solicitações dos clientes, verifica a viabilidade dos serviços, organiza informações sobre as coletas e gera ordens de serviço para encaminhamento à equipe de logística.')";

String sql8 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Supervisor de Logística', 4500.00, " +
    "'Organiza as rotas de coleta, distribui as ordens de serviço entre os motoristas, acompanha os prazos e supervisiona as atividades de transporte.')";

String sql9 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Motorista de Coleta', 3000.00, " +
    "'Conduz os veículos da empresa, realiza a coleta de materiais recicláveis nos endereços dos clientes e transporta os resíduos até a unidade de reciclagem.')";

String sql10 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Ajudante de Coleta', 1800.00, " +
    "'Auxilia os motoristas durante as coletas, realizando carregamento, descarregamento, organização e movimentação dos materiais recicláveis.')";

String sql11 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Gerente de Operações', 6000.00, " +
    "'Administra as atividades da unidade de reciclagem, supervisionando os funcionários, controlando a produtividade e garantindo o funcionamento das operações.')";

String sql12 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Supervisor de Triagem', 3500.00, " +
    "'Coordena os funcionários responsáveis pela separação dos materiais recicláveis, organiza as equipes e acompanha a qualidade da triagem.')";

String sql13 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Operador de Máquinas', 2500.00, " +
    "'Opera equipamentos utilizados no processamento dos materiais recicláveis, como prensas, trituradores e máquinas de compactação.')";

String sql14 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Auxiliar de Triagem', 1650.00, " +
    "'Realiza a separação manual dos materiais recicláveis, identificando e classificando papel, plástico, vidro, metais e outros resíduos.')";

String sql15 =
    "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES " +
    "('Assistente Administrativo e Financeiro', 3000.00, " +
    "'Realiza atividades administrativas e financeiras, incluindo controle de pagamentos, recebimentos, emissão de documentos, organização de registros e apoio à gestão.')";

        
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             Statement stmt = conexao.createStatement()) {

            stmt.execute(sqlCargo);
            System.out.println("Tabela 'Cargo' criada com sucesso!");

            stmt.execute(sqlEnderecoFuncionario);

            System.out.println("Tabela 'EnderecoFuncionario' criada com sucesso!");

            stmt.execute(sqlHorarios);
            System.out.println("Tabela 'Horarios' criada com sucesso!");

            stmt.execute(sqlFuncionario);
            System.out.println("Tabela 'Funcionario' criada com sucesso!");

            stmt.execute(sqlTelefoneFuncionario);
            System.out.println("Tabela 'TelefoneFuncionario' criada com sucesso!");

            stmt.execute(sqlRegistrosDeHorarios);
            System.out.println("Tabela 'RegistrosDeHorarios' criada com sucesso!");

            stmt.execute(sqlUsuarios);
            System.out.println("Tabela 'Usuarios' criada com sucesso!");

            stmt.execute(sqlCliente);
            System.out.println("Tabela 'tb_cliente' criada com sucesso!");
            
            stmt.execute(sqlPessoaJuridica);
            System.out.println("Tabela 'tb_pessoa_juridica' criada com sucesso!");

            stmt.execute(sqlPessoaFisica);
            System.out.println("Tabela 'tb_pessoa_fisica' criada com sucesso!");

            stmt.execute(sqlTelefone);
            System.out.println("Tabela 'tb_telefone' criada com sucesso!");

            stmt.execute(sqlEndereco);
            System.out.println("Tabela 'tb_endereco' criada com sucesso!");

            stmt.execute(sqlAdmin);
            System.out.println("Tabela 'Admin' criada com sucesso!");

            boolean cargosVazios;
            try (java.sql.ResultSet resultado = stmt.executeQuery("SELECT COUNT(*) FROM Cargo")) {
                resultado.next();
                cargosVazios = resultado.getInt(1) == 0;
            }

            if (cargosVazios) {
            stmt.execute(sql1);
            stmt.execute(sql2);
            stmt.execute(sql3);
            stmt.execute(sql4);
            stmt.execute(sql5);
            stmt.execute(sql6);
            stmt.execute(sql7);
            stmt.execute(sql8);
            stmt.execute(sql9);
            stmt.execute(sql10);
            stmt.execute(sql11);
            stmt.execute(sql12);
            stmt.execute(sql13);
            stmt.execute(sql14);
            stmt.execute(sql15);
            System.out.println("Cargos cadastrados com sucesso!");
        }

        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
            e.printStackTrace();
        } finally {
            input.close();
        }
    }
}
