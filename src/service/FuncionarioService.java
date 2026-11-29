package service;

import java.sql.Connection;
import java.util.List;
import entities.Cargo;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import repository.FuncionarioRepository;

public class FuncionarioService {
    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioService() {
        this.funcionarioRepository = new FuncionarioRepository();
    }

    public FuncionarioService(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    public Integer getIdFuncionario(Funcionario funcionario) {
        return funcionario.getIdFuncionario();
    }

    public String getNomeCompleto(Funcionario funcionario) {
        return funcionario.getNomeCompleto();
    }

    public String getCpf(Funcionario funcionario) {
        return funcionario.getCpf();
    }

    public String getMatricula(Funcionario funcionario) {
        return funcionario.getMatricula();
    }

    public int cadastrarFuncionario(Connection conn, Funcionario funcionario, EnderecoFuncionario endereco, Cargo cargo) {
        return funcionarioRepository.cadastrarFuncionario(conn, funcionario, endereco, cargo);
    }

    public Funcionario getFuncionario(int idFuncionario) {
        return funcionarioRepository.getFuncionario(idFuncionario);
    }

    public List<Funcionario> listarTodos() {
        return funcionarioRepository.listarTodos();
    }

    public boolean deletarFuncionario(int idFuncionario) {
        return funcionarioRepository.deletarFuncionarios(idFuncionario);
    }

    public boolean editarCampo(int idFuncionario, String coluna, Object valor) {
        return funcionarioRepository.editarCampo(idFuncionario, coluna, valor);
    }
}
