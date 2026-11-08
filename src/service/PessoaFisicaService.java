package service;

import entities.PessoaFisica;
import repository.PessoaFisicaRepository;

import java.util.List;

public class PessoaFisicaService {
    private final PessoaFisicaRepository pessoaFisicaRepository;

    public PessoaFisicaService(PessoaFisicaRepository pessoaFisicaRepository) {
        this.pessoaFisicaRepository = pessoaFisicaRepository;
    }

    public void salvarPessoaFisica(PessoaFisica pessoaFisica) {
        pessoaFisicaRepository.salvar(pessoaFisica);
    }

    public PessoaFisica buscarPorId(Integer id) {
        return pessoaFisicaRepository.buscarPorId(id);
    }

    public List<?> listarPessoasFisicas(){
        return pessoaFisicaRepository.listar();
    }

    public void deletarPessoaFisica(Integer id){
        pessoaFisicaRepository.deletarPorId(id);
    }

}