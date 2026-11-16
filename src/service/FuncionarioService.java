package service;

import java.sql.Connection;
import entities.Cargo;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import repository.FuncionarioRepository;

public class FuncionarioService {
    FuncionarioRepository funcionarioRepository = new FuncionarioRepository();
    
    public FuncionarioService(){}
    
    public int cadastrarFuncionario(Connection conn, Funcionario funcionario, EnderecoFuncionario endereco, Cargo cargo) {
        return funcionarioRepository.cadastrarFuncionario(conn, funcionario, endereco, cargo);
    }
}
