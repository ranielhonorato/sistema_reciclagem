package service;

import entities.PessoaFisica;
import repository.PessoaFisicaRepository;

public class PessoaFisicaService {
    private final PessoaFisicaRepository pessoaFisicaRepository;

    public PessoaFisicaService(PessoaFisicaRepository pessoaFisicaRepository) {
        this.pessoaFisicaRepository = pessoaFisicaRepository;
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

    public void salvarPessoaFisica(PessoaFisica pessoaFisica) {
        pessoaFisicaRepository.inserirCliente(pessoaFisica);
    }
}