package util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import conexao.ConexaoBanco;

public class ValidadorDadosUtil {

    public void validarSalario(double salario) {
        double maximo = 100000;
        double minimo = 1500;

        if (salario > maximo) {
            throw new IllegalArgumentException("O salário não pode ser maior que R$" + maximo);
        }

        if (salario < minimo) {
            throw new IllegalArgumentException("O salário não pode ser meno que R$" + minimo);
        }
    }

    public void validarNome(String nome) {
        if (nome == null) {
            throw new IllegalArgumentException("O nome não pode ser nulo!");
        }
        if (nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio!");
        }

        String nomeLimpo = nome.trim();
        if (!nomeLimpo.trim().matches("^[a-zA-Z\\s]+$")) {
            throw new IllegalArgumentException("O nome não pode conter números ou caracteres especiais");
        }
    }

    public void validarEmail(String email) {
        String emailLimpo = email.trim();
        if (!emailLimpo.matches("^[a-zA-Z0-9.+_%-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Email inválido, digite um formato valido ex: exemplo@email.com");
        }
    }

    public void validarTelefone(String telefone) {
        String telefoneLimpo = telefone.trim();
        if (!telefoneLimpo.matches("[0-9]{11}")) {
            throw new IllegalArgumentException("Telefone inválido, digite um numero válido ex: (99) 9 9999-9999");
        }
    }

    public void validarCpf(String cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("CPF inválido, digite os 11 digitos do seu CPF!");
        }
        if (cpf.isBlank()) {
            throw new IllegalArgumentException("O CPF não pode ser vazio!");
        }

        String cpfLimpo = cpf.trim();
        if (!cpfLimpo.matches("^[0-9]{11}$")) {
            throw new IllegalArgumentException("CPF inválido, digite os 11 digitos do CPF sem pontos ou traços!");
        }
    }

    public void validarCnpj(String cnpj) {
        if (cnpj == null) {
            throw new IllegalArgumentException("CNPJ inválido, digite os 14 digitos do seu CNPJ!");
        }
        if (cnpj.isBlank()) {
            throw new IllegalArgumentException("O CNPJ não pode ser vazio!");
        }

        String cnpjLimpo = cnpj.trim();
        if (!cnpjLimpo.trim().matches("^[0-9]{14}$")) {
            throw new IllegalArgumentException("CNPJ inválido, digite os 14 digitos do CNPJ sem pontos ou traços!");
        }
    }

    public static boolean isString(Object obj) {
        return obj != null && obj instanceof String;
    }

    public LocalDate validarData(String data) {
        DateTimeFormatter formatacaoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            return LocalDate.parse(data, formatacaoData);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("Data inválida ou formato diferente de dd/MM/yyy!");
        }
    }

    public static boolean verificarIdBancoDados(Integer id, String tabela) {
        String sqlVerificarId = "SELECT id FROM " + tabela + " WHERE id = ?";
        try (Connection conexao = ConexaoBanco.obterConexao()) {

            try (PreparedStatement stmChecar = conexao.prepareStatement(sqlVerificarId)) {
                stmChecar.setInt(1, id);
                ResultSet rs = stmChecar.executeQuery();

                if (rs.next() == false) {
                    return false;
                }

            } catch (SQLException e) {
                System.out.println("Erro ao buscar ID " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Erro de conexão com o banco: " + e.getMessage());
        }
        return true;
    }
}