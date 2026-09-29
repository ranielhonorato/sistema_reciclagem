package service;

import entities.PessoaFisica;

public class PessoaJuridicaService {

    public void validarFormulario(PessoaFisica pessoaFisica) {
        validarNome(pessoaFisica.getNome());
        validarCpf(pessoaFisica.getCpf());
        validarEmail(pessoaFisica.getEmail());
    }

    public void validarNome(String nome) {
        if (nome == null) {
            throw new IllegalArgumentException("O nome não pode ser nulo!");
        }
        if (nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio!");
        }
        if (!nome.trim().matches("^[a-zA-Z\\s]+$")) {
            throw new IllegalArgumentException("O nome não pode conter números ou caracteres especiais");
        }
    }

    public void validarCpf(String cpf) {
        if (cpf == null || cpf.trim().isEmpty() || !cpf.trim().matches("^[0-9]{11}$")) {
            throw new IllegalArgumentException("CPF inválido, digite os 11 digitos do seu CPF!");
        }
        if (cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("O CPF não pode ser vazio!");
        }
        if (!cpf.trim().matches("^[0-9]{11}$")) {
            throw new IllegalArgumentException("CPF inválido, digite os 11 digitos do CPF sem pontos ou traços!");
        }

    }

    public void validarEmail(String email) {
        if (!email.trim().matches("^[a-zA-Z0-9.+-_%]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Email inválido, digite um formato valido ex: exemplo@email.com");
        }
    }
}