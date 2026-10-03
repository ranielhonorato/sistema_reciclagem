package service;

import entities.PessoaJuridica;
import repository.PessoaRepository;
import util.ValidadorClienteUtil;

public class PessoaJuridicaService {
    private final PessoaRepository pessoaRepository = new PessoaRepository();

    public void validarCnpj(String cnpj) {
        if (cnpj == null) {
            throw new IllegalArgumentException("CNPJ inválido, digite os 14 digitos do seu CNPJ!");
        }
        if (cnpj.isBlank()) {
            throw new IllegalArgumentException("O CNPJ não pode ser vazio!");
        }

        String cnpjLimpo = cnpj.trim();
        if (!cnpjLimpo.trim().matches("^[0-9]{14}$")) {
            throw new IllegalArgumentException("CNPJ inválido, digite os 11 digitos do CNPJ sem pontos ou traços!");
        }
    }

    public void salvarPessoaJuridica(PessoaJuridica pessoaJuridica) {
        pessoaRepository.inserirCliente(pessoaJuridica);
    }
}