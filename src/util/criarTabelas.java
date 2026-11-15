package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class criarTabelas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/Teste?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

        System.out.print("Usuario: ");
        String usuario = input.next();

        System.out.print("Senha: ");
        String senha = input.next();

        String sql1 = "CREATE TABLE IF NOT EXISTS Cargo ("
                + "idCargo INT AUTO_INCREMENT PRIMARY KEY, "
                + "nomeCargo VARCHAR(100) NOT NULL, "
                + "valorSalario DOUBLE NOT NULL, "
                + "descricao TEXT NOT NULL"
                + ")";


        String sql2 = "CREATE TABLE IF NOT EXISTS EnderecoFuncionario ("
                + "idEndereco INT AUTO_INCREMENT PRIMARY KEY, "
                + "logradouro TEXT NOT NULL, "
                + "numero TEXT NOT NULL"
                + "complemento TEXT, "
                + "bairro TEXT NOT NULL, "
                + "cidade TEXT NOT NULL, "
                + "estado TEXT NOT NULL, "
                + "cep TEXT NOT NULL"
                + ")";

        String sql3 = "CREATE TABLE IF NOT EXISTS Horarios ("
                + "idHorarios INT PRIMARY KEY AUTO_INCREMENT, "
                + "entrada VARCHAR(5), "
                + "saidaAlmoco VARCHAR(5), "
                + "voltaAlmoco VARCHAR(5), "
                + "saida VARCHAR(5)"
                + ")";

        String sql4 = "CREATE TABLE IF NOT EXISTS Funcionario ("
                + "idFuncionario INT AUTO_INCREMENT PRIMARY KEY, "
                + "nomeCompleto VARCHAR(100) NOT NULL, "
                + "cpf VARCHAR(11) NOT NULL, "
                + "matricula VARCHAR(10) UNIQUE, "
                + "idEndereco INT NOT NULL, "
                + "idCargo INT NOT NULL, "
                + "CONSTRAINT fk_Funcionario_Cargo FOREIGN KEY (idCargo) REFERENCES Cargo(idCargo), "
                + "CONSTRAINT fk_Funcionario_EnderecoFuncionario FOREIGN KEY (idEndereco) REFERENCES EnderecoFuncionario(idEndereco)"
                + ")";

        String sql5 = "CREATE TABLE IF NOT EXISTS TelefoneFuncionario ("
                + "idTelefone INT AUTO_INCREMENT PRIMARY KEY, "
                + "numeroTelefone VARCHAR(11) NOT NULL, "
                + "matricula VARCHAR(6) NOT NULL, "
                + "CONSTRAINT fkTelefoneFuncionario_Funcionario FOREIGN KEY (matricula) REFERENCES Funcionario(matricula)"
                + ")";

        String sql6 = "CREATE TABLE IF NOT EXISTS RegistrosDeHorarios ("
                + "idRegistroHorario INT AUTO_INCREMENT PRIMARY KEY, "
                + "idFuncionario INT NOT NULL, "
                + "idHorarios INT NOT NULL, "
                + "data VARCHAR(10) NOT NULL, "
                + "CONSTRAINT fk_RegistrosDeHorarios_Funcionario FOREIGN KEY (idFuncionario) REFERENCES Funcionario(idFuncionario), "
                + "CONSTRAINT fk_RegistrosDeHorarios_Horarios FOREIGN KEY (idHorarios) REFERENCES Horarios(idHorarios)"
                + ")";

        String sql17 = "CREATE TABLE IF NOT EXISTS tb_cliente ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "nome VARCHAR(90), "
                + "email VARCHAR(100)"
                + ");";

        String sql18 = "CREATE TABLE IF NOT EXISTS tb_pessoa_juridica ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "cnpj VARCHAR(14) NOT NULL, "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_pj_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
                + "CONSTRAINT cpnj_unico UNIQUE (cnpj)"
                + ");";

        String sql19 = "CREATE TABLE IF NOT EXISTS tb_pessoa_fisica ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "data_nascimento DATE NOT NULL, "
                + "cpf VARCHAR(11) NOT NULL, "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_pf_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE, "
                + "CONSTRAINT cpf_unico UNIQUE (cpf)"
                + ");";

        String sql20 = "CREATE TABLE IF NOT EXISTS tb_telefone ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "telefone VARCHAR(11), "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT telefone_unico UNIQUE (telefone), "
                + "CONSTRAINT fk_telefone_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
                + ");";

        String sql21 = "CREATE TABLE IF NOT EXISTS tb_endereco ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "rua VARCHAR(90), "
                + "bairro VARCHAR(90), "
                + "cep VARCHAR(8), "
                + "cliente_id INT NOT NULL, "
                + "CONSTRAINT fk_endereco_cliente FOREIGN KEY (cliente_id) REFERENCES tb_cliente(id) ON DELETE CASCADE"
                + ");";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             Statement stmt = conexao.createStatement()) {

            stmt.execute(sql1);
            System.out.println("Tabela 'Cargo' criado com sucesso!");

            stmt.execute(sql2);
            System.out.println("Tabela 'Endereco' criado com sucesso!");

            stmt.execute(sql3);
            System.out.println("Tabela 'Horarios' criado com sucesso!");

            stmt.execute(sql4);
            System.out.println("Tabela 'Funcionario' criado com sucesso!");

            stmt.execute(sql5);
            System.out.println("Tabela 'TelefoneFuncionario' criado com sucesso!");

            stmt.execute(sql6);
            System.out.println("Tabela 'RegistrosDeHorarios' criado com sucesso!");

            stmt.execute(sql17);
            System.out.println("Tabela 'tb_cliente' criada com sucesso!");

            stmt.execute(sql18);
            System.out.println("Tabela 'tb_pessoa_juridica' criada com sucesso!");

            stmt.execute(sql19);
            System.out.println("Tabela 'tb_pessoa_fisica' criada com sucesso!");

            stmt.execute(sql20);
            System.out.println("Tabela 'tb_telefone' criada com sucesso!");

            stmt.execute(sql21);
            System.out.println("Tabela 'tb_endereco' criada com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
