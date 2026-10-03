package util;

public class ValidadorClienteUtil {
   
    public static void validarNome(String nome) {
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

    public static void validarEmail(String email) {
        String emailLimpo = email.trim();
        if (!emailLimpo.matches("^[a-zA-Z0-9.+-_%]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Email inválido, digite um formato valido ex: exemplo@email.com");
        }
    }

    public static void validarTelefone(String telefone){
        String telefoneLimpo = telefone.trim();
        if (!telefoneLimpo.matches("[0-9]{11}")){
            throw new IllegalArgumentException("Telefone inválido, digite um numero válido ex: (99) 9 9999-9999");
        }
    }
}