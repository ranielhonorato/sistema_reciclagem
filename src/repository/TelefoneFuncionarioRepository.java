package repository;

import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import conexao.ConexaoBanco;
import entities.TelefoneFuncionario;

public class TelefoneFuncionarioRepository {
    public TelefoneFuncionarioRepository(){}

    public int cadastrar(TelefoneFuncionario telefone) {
        String sql = "INSERT INTO TelefoneFuncionario (matricula, numeroTelefone) VALUES ( ?, ?)";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, telefone.getMatricula());
            pstmt.setString(2, telefone.getNumeroTelefone());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    telefone.setIdTelefone(id);
                    return id;
                }
            }
            throw new RuntimeException("Não foi possível obter o ID gerado pelo banco.");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar o telefone: " + e.getMessage(), e);
        }
    }


    public TelefoneFuncionario getNumeroTelefone(int idTelefone) {
        String sql = "SELECT idTelefone, matricula, numeroTelefone FROM TelefoneFuncionario WHERE idTelefone = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idTelefone);

            try (ResultSet resultado = pstmt.executeQuery()) {
                if (resultado.next()) {
                    return new TelefoneFuncionario(
                        resultado.getInt("idTelefone"),
                        resultado.getString("matricula"),
                        resultado.getString("numeroTelefone")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao buscar o Telefone: " + erro.getMessage(), erro);
        }
        return null;
    }


    public List<TelefoneFuncionario> listarTodos() {
        String sql = "SELECT idTelefone, matricula, numeroTelefone, FROM Telefone";
        List<TelefoneFuncionario> telefonesDosFuncionarios = new ArrayList<>();

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet resultado = pstmt.executeQuery()) {

            while (resultado.next()) {
                telefonesDosFuncionarios.add(new TelefoneFuncionario(
                    resultado.getInt("idTelefone"),
                    resultado.getString("matricula"),
                    resultado.getString("numeroTelefone")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar cargos: " + e.getMessage(), e);
        }
        return telefonesDosFuncionarios;
    }
    

    public boolean deletarNumeroTelefone(int idTelefone) {
        String sql = "DELETE FROM TelefoneFuncionario WHERE idTelefone = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idTelefone);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao deletar o telefone: " + erro.getMessage(), erro);
        }
    }


    public boolean editarNumeroTelefone(int idTelefone, String novoNumero) {
        String sql = "UPDATE TelefoneFuncionario SET numeroTelefone = ? WHERE idTelefone = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, novoNumero);
            pstmt.setInt(2, idTelefone);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao editar o número do telefone: " + erro.getMessage(), erro);
        }
    }
}
