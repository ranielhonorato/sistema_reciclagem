package service;

import entities.PessoaFisica;
import entities.PessoaJuridica;
import repository.PessoaRepository;
import util.ValidadorClienteUtil;

public class PessoaFisicaService {
    private final PessoaRepository pessoaRepository = new PessoaRepository();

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
        pessoaRepository.inserirCliente(pessoaFisica);
    }
}