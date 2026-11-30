package util;

import conexao.ConexaoBanco;
import java.sql.Connection;
import java.sql.PreparedStatement; 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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


    public static boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


    public static void validarEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("Estado (UF) é obrigatório.");
        }
        String uf = estado.trim().toUpperCase();
        if (uf.length() != 2) {
            throw new IllegalArgumentException("UF deve ter 2 letras. Recebido: " + estado);
        }
    }


    public void validarCEP(String cep) {
        if (cep == null || cep.isBlank()) {
            throw new IllegalArgumentException("CEP é obrigatório.");
        }
        String digitos = cep.replaceAll("\\D", "");
        if (digitos.length() != 8) {
            throw new IllegalArgumentException("CEP deve ter 8 dígitos. Recebido: " + cep);
        }
    }


    public static void validarLogradouro(String nomeRua) {
        if (nomeRua == null || nomeRua.isBlank()) {
            throw new IllegalArgumentException("Erro: O nome do Logradouro não pode ser vazio.");
        }
        String nomeRuaLimpo = nomeRua.trim();
        if (!nomeRuaLimpo.matches("[a-zA-Z0-9 À-ÿ]+")) {
            throw new IllegalArgumentException("Erro: O nome do Logradouro possui caracteres inválidos.");
        }
    }


    public static void validarBairro(String bairro) {
        if (bairro == null || bairro.isBlank()) {
            throw new IllegalArgumentException("Erro: O nome do bairro não pode ser vazio.");
        }
        String bairroLimpo = bairro.trim();
        if (!bairroLimpo.matches("[a-zA-Z0-9 À-ÿ]+")) {
            throw new IllegalArgumentException("Erro: O nome do bairro possui caracteres inválidos.");
        }
    }


    public static void validarCep(String cep) {
        if (cep == null || cep.isBlank()) {
            throw new IllegalArgumentException("Erro: O cep não pode ser vazio.");
        }
        String cepLimpo = cep.trim();
        if (!cepLimpo.matches("\\d{5}-?\\d{3}")) {
            throw new IllegalArgumentException("CEP inválido, digite um cep com 8 digitos ex: 00000-000 ou 00000000.");
        }
    }


    public static String validarNumeroResidencia(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Número não pode ser nulo.");
        }

        String normalizado = valor.trim().toUpperCase();

        if (normalizado.equals("SN")) {
            return "SN";
        }

        if (normalizado.matches("\\d+")) {
            int numero = Integer.parseInt(normalizado);
            if (numero > 0) {
                return String.valueOf(numero);
            }
            throw new IllegalArgumentException("Número deve ser maior que zero.");
        }

        throw new IllegalArgumentException("Número inválido. Informe um inteiro positivo ou \"SN\".");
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
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Erro de conexão com o banco: " + e.getMessage());
            return false;
        }
    }


    public static boolean validarSenha(String senha) {
        if (senha == null || senha.length() < 8) {
            return false;
        }

        boolean temMaiuscula = false;
        boolean temMinuscula = false;
        boolean temNumero = false;

        for (char c : senha.toCharArray()) {
            if (Character.isUpperCase(c)) {
                temMaiuscula = true;
            } else if (Character.isLowerCase(c)) {
                temMinuscula = true;
            } else if (Character.isDigit(c)) {
                temNumero = true;
            }
        }

        return temMaiuscula && temMinuscula && temNumero;
    }}
