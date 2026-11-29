package service;

import java.sql.Connection;
import entities.Funcionario;
import entities.Usuario;
import repository.UsuarioRepository;

public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Integer getIDUsuario(Usuario usuario) {
        return usuario.getIdUsuario();
    }

    public Integer getIDFuncionario(Usuario usuario) {
        return usuario.getIdFuncionario();
    }

    public String getNomeUsuario(Usuario usuario) {
        return usuario.getNomeUsuario();
    }

    public String getSenha(Usuario usuario) {
        return usuario.getSenha();
    }

    public int cadastrarUsuario(Connection conn, Usuario usuario, Funcionario funcionario) {
        return usuarioRepository.cadastrar(conn, usuario, funcionario);
    }

    public Usuario getUsuarioPorID(int idUsuario) {
        return usuarioRepository.getUsuarioPorID(idUsuario);
    }

    public Usuario getUsuarioPorNome(String nomeUsuario){
        return usuarioRepository.getUsuarioPorNome(nomeUsuario);
    }

    public boolean verificarLogin(String nomeUsuario, String senha) {
        return usuarioRepository.verificarLogin(nomeUsuario, senha);
    }
}
