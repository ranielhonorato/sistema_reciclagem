package service;

import java.util.List;

import entities.EnderecoFuncionario;
import java.sql.Connection;
import repository.EnderecoFuncionarioRepository;


public class EnderecoFuncionarioService {
    private final EnderecoFuncionarioRepository enderecoFuncionarioRepository;
    
    public EnderecoFuncionarioService() {
        this.enderecoFuncionarioRepository = new EnderecoFuncionarioRepository();
    }
    

    public EnderecoFuncionarioService(EnderecoFuncionarioRepository enderecoFuncionarioRepository) {
        this.enderecoFuncionarioRepository = enderecoFuncionarioRepository;
    }


    public Integer getIDEndereco(EnderecoFuncionario enderecoFuncionario){
        return enderecoFuncionario.getIdEndereco();
    }


    public int cadastrarEnderecoFuncionario(Connection conn, EnderecoFuncionario enderecoFuncionario) {
        return enderecoFuncionarioRepository.cadastrar(conn, enderecoFuncionario);
    }


    public List<EnderecoFuncionario> listarTodosOsEnderecos() {
        return enderecoFuncionarioRepository.listarTodos();
    }


    public EnderecoFuncionario getEnderecoFuncionario(int idEnderecoFuncionario){
        return enderecoFuncionarioRepository.getEndereco(idEnderecoFuncionario);
    }


    public boolean deletarEnderecoFuncionario(int idEnderecoFuncionario) {
        return enderecoFuncionarioRepository.deletarEndereco(idEnderecoFuncionario);
    }

    
    public boolean editarCampo(int idEndereco, String coluna, Object valor) {
        return enderecoFuncionarioRepository.editarCampo(idEndereco, coluna, valor);
    }
}
