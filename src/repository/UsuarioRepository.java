package repository;

import conexao.ConexaoBanco;
import entities.Funcionario;
import entities.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsuarioRepository {
    protected FuncionarioRepository funcionario = new FuncionarioRepository();
    public UsuarioRepository() {}


    public int cadastrar(Connection conn, Usuario usuario, Funcionario funcionario) {
        String sql = "INSERT INTO Usuarios (idFuncionario, usuario, senha) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, funcionario.getIdFuncionario());
            pstmt.setString(2, usuario.getNomeUsuario());
            pstmt.setString(3, usuario.getSenha());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()){
                if (rs.next()) {
                    int id = rs.getInt(1);
                    usuario.setIdUsuario(id);
                    return id;
                }
            } throw new RuntimeException("Não foi possível obter o ID gerado pelo banco.");
        
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar usuário: " + e.getMessage());
        }
    }


    public Usuario getUsuarioPorID(int idUsuario) {
    String sql = "SELECT idUsuario, idFuncionario, usuario FROM Usuarios WHERE idUsuario = ?";

    try (Connection conn = ConexaoBanco.obterConexao();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, idUsuario);

        try (ResultSet resultado = pstmt.executeQuery()) {
            if (resultado.next()) {
                return new Usuario(
                    resultado.getInt("idUsuario"),
                    funcionario.getFuncionario(resultado.getInt("idFuncionario")),
                    resultado.getString("usuario")
                );
            }
        }

    } catch (SQLException erro) {
        throw new RuntimeException("Erro ao buscar usuario: " + erro.getMessage());
    }
    return null;
}


    public Usuario getUsuarioPorNome(String nomeUsuario){
    String sql = "SELECT idUsuario, idFuncionario, usuario FROM Usuarios WHERE usuario = ?";

    try (Connection conn = ConexaoBanco.obterConexao();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, nomeUsuario);

        try (ResultSet resultado = pstmt.executeQuery()) {
            if (resultado.next()) {
                return new Usuario(
                    resultado.getInt("idUsuario"),
                    funcionario.getFuncionario(resultado.getInt("idFuncionario")),
                    resultado.getString("usuario")
                );
            }
        }
    } catch (SQLException erro) {
        throw new RuntimeException("Erro ao buscar usuario: " + erro.getMessage());
    }
    return null;
}


    public boolean deletarUsuario(int idUsuaraio) {
    String sql = "DELETE FROM Usuario WHERE idUsuario = ?";

    try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, idUsuaraio);
        return pstmt.executeUpdate() > 0;

    } catch (SQLException erro) {
        throw new RuntimeException("Erro ao deletar Usuario: " + erro.getMessage(), erro);
    }

    }


    public boolean verificarLogin(String nomeUsuario, String senha) {
        if (nomeUsuario == null || nomeUsuario.isBlank()
                || senha == null || senha.isBlank()) {
            return false;
        }

        String sql = "SELECT senha FROM usuarios WHERE usuario  = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nomeUsuario);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String senhaArmazenada = rs.getString("senha");
                    if (senhaArmazenada.equals(senha)) {
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
