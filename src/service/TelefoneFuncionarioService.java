package service;

import entities.TelefoneFuncionario;
import java.sql.Connection;
import java.util.List;
import repository.TelefoneFuncionarioRepository;

public class TelefoneFuncionarioService {
    TelefoneFuncionarioRepository telefoneFuncionarioRepository;
     
    public TelefoneFuncionarioService() {
        this.telefoneFuncionarioRepository = new TelefoneFuncionarioRepository();
    }


    public int cadastrar(Connection conn, TelefoneFuncionario telefone) {
        return telefoneFuncionarioRepository.cadastrar(conn, telefone);
    }

    public TelefoneFuncionario getNumeroTelefone(int idTelefone) {
        return telefoneFuncionarioRepository.getNumeroTelefone(idTelefone);
    }

    public List<TelefoneFuncionario> listarTodos() {
        return telefoneFuncionarioRepository.listarTodos();
    }

    public boolean deletarNumeroTelefone(int idTelefone) {
        return telefoneFuncionarioRepository.deletarNumeroTelefone(idTelefone);
    }

    public boolean editarNumeroTelefone(int idTelefone, String novoNumero) {
        return telefoneFuncionarioRepository.editarNumeroTelefone(idTelefone, novoNumero);
    }
}

