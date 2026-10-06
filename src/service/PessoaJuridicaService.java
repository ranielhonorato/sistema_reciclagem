package service;

import entities.PessoaJuridica;
import repository.PessoaFisicaRepository;
import repository.PessoaJuridicaRepository;

public class PessoaJuridicaService {
    private final PessoaJuridicaRepository pessoaJuridicaRepository;

    public PessoaJuridicaService(PessoaJuridicaRepository pessoaJuridicaRepository){
        this.pessoaJuridicaRepository = pessoaJuridicaRepository;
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

    public void salvarPessoaJuridica(PessoaJuridica pessoaJuridica) {
        pessoaJuridicaRepository.inserirCliente(pessoaJuridica);
    }
}