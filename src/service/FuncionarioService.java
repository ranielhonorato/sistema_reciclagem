package service;

import entities.Cargo;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import repository.FuncionarioRepository;

public class FuncionarioService {
    FuncionarioRepository funcionarioRepository = new FuncionarioRepository();
    
    public FuncionarioService(){}
    
    public int cadastrarFuncionario(Funcionario funcionario, EnderecoFuncionario endereco, Cargo cargo) {
        return funcionarioRepository.cadastrarFuncionario(funcionario, endereco, cargo);
    }
}
