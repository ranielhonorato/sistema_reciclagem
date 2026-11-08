package service;

import entities.PessoaFisica;
import repository.PessoaFisicaRepository;

import java.util.List;

public class PessoaFisicaService {
    private final PessoaFisicaRepository pessoaFisicaRepository;

    public PessoaFisicaService(PessoaFisicaRepository pessoaFisicaRepository) {
        this.pessoaFisicaRepository = pessoaFisicaRepository;
    }

    public void salvar(PessoaFisica pessoaFisica) {
        pessoaFisicaRepository.salvar(pessoaFisica);
    }

    public PessoaFisica buscarPorId(Integer id) {
        return pessoaFisicaRepository.buscarPorId(id);
    }

    public List<PessoaFisica> listar(){
        return pessoaFisicaRepository.listar();
    }

    public boolean deletarPorId(Integer id){
        return pessoaFisicaRepository.deletarPorId(id);
    }

}