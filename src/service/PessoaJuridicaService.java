package service;

import java.util.List;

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

    public boolean deletarPorId(Integer id){
        return pessoaJuridicaRepository.deletarPorId(id);
    }

    public List<PessoaJuridica> listar(){
        return pessoaJuridicaRepository.listar();
    }
}