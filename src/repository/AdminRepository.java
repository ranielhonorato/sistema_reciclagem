package repository;

import conexao.ConexaoBanco;
import entities.Admin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Set;

public class AdminRepository {
    public AdminRepository() {
    }

     public int cadastrar(Connection conn, Admin admin) {
        String sql = "INSERT INTO Admin (usuario, senha) VALUES (?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, admin.getNomeUsuario());
            pstmt.setString(2, admin.getSenha());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    admin.setIdAdmin(id);
                    System.out.println("Novo administrador cadastrado com sucesso.");
                    return id;
                }
            }
            throw new RuntimeException("Não foi possível obter o ID gerado pelo banco.");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar o Adminstrador: " + e.getMessage());
        }
    }


    public Admin getAdminPorID(int idAdmin) {
        String sql = "SELECT idAdmin, usuario, senha FROM Admin WHERE idAdmin = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idAdmin);

            try (ResultSet resultado = pstmt.executeQuery()) {
                if (resultado.next()) {
                    return new Admin(
                        resultado.getInt("idAdmin"),
                        resultado.getString("usuario"),
                        resultado.getString("senha")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao buscar cargo: " + erro.getMessage());
        }
        return null;
    }


    public Admin getAdminPorNome(String nomeUsuario){
         String sql = "SELECT idAdmin, usuario, senha FROM Admin WHERE usuario = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nomeUsuario);

            try (ResultSet resultado = pstmt.executeQuery()) {
                if (resultado.next()) {
                    return new Admin(
                        resultado.getInt("idAdmin"),
                        resultado.getString("usuario"),
                        resultado.getString("senha")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao buscar Admin: " + erro.getMessage());
        }
        return null;
    }


    public boolean deletarAdmin(int idAdmin) {
        String sql = "DELETE FROM Admin WHERE idAdmin = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idAdmin);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao deletar Admin: " + erro.getMessage(), erro);
        }
    }


    public boolean editarCampo(int idAdmin, String coluna, Object valor) {
    Set<String> colunasPermitidas = Set.of(
        "usuario", "senha"
    );

    if (!colunasPermitidas.contains(coluna)) {
        throw new IllegalArgumentException("Coluna inválida: " + coluna);
    }

    String sql = "UPDATE Admin SET " + coluna + " = ? WHERE idAdmin = ?";

    try (Connection conn = ConexaoBanco.obterConexao();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setObject(1, valor);
        pstmt.setInt(2, idAdmin);
        return pstmt.executeUpdate() > 0;

    } catch (SQLException erro) {
        throw new RuntimeException("Erro ao editar " + coluna + ": " + erro.getMessage(), erro);
    }
}


    public boolean verificarLogin(String nomeUsuario, String senha) {
        if (nomeUsuario == null || nomeUsuario.isBlank()
                || senha == null || senha.isBlank()) {
            return false;
        }

        String sql = "SELECT senha FROM Admin WHERE usuario  = ?";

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
