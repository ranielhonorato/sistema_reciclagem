package service;

import entities.PessoaJuridica;
import repository.PessoaJuridicaRepository;

public class PessoaJuridicaService {
    private final PessoaJuridicaRepository pessoaJuridicaRepository;

    public PessoaJuridicaService(PessoaJuridicaRepository pessoaJuridicaRepository) {
        this.pessoaJuridicaRepository = pessoaJuridicaRepository;
    }

    public void salvarPessoaJuridica(PessoaJuridica pessoaJuridica) {
        pessoaJuridicaRepository.salvar(pessoaJuridica);
    }

    public PessoaJuridica buscarPorId(Integer id){
        return pessoaJuridicaRepository.buscarPorId(id);
    }
}