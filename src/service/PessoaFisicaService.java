package service;

import entities.Pessoa;
import entities.PessoaFisica;
import repository.PessoaFisicaRepository;

import java.sql.SQLException;
import java.util.ArrayList;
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

    public List<Pessoa> listarPessoasFisicas(){
        return pessoaFisicaRepository.listarPessoasFisica();
    }

    public void deletarPessoaFisica(Integer id){
        pessoaFisicaRepository.deletarPessoaFisica(id);
    }
}