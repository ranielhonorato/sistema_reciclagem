package repository;

import conexao.ConexaoBanco;
import entities.Cargo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CargoRepository {

    public CargoRepository() {}

    public int cadastrar(Cargo cargo) {
        String sql = "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, cargo.getNomeCargo());
            pstmt.setDouble(2, cargo.getValorSalario());
            pstmt.setString(3, cargo.getDescricao());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    cargo.setIdCargo(id);
                    return id;
                }
            }
            throw new RuntimeException("Não foi possível obter o ID gerado pelo banco.");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar cargo: " + e.getMessage(), e);
        }
    }

    
    public Cargo getCargoPorID(int idCargo) {
        String sql = "SELECT idCargo, nomeCargo, valorSalario, descricao FROM Cargo WHERE idCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idCargo);

            try (ResultSet resultado = pstmt.executeQuery()) {
                if (resultado.next()) {
                    return new Cargo(
                        resultado.getInt("idCargo"),
                        resultado.getString("nomeCargo"),
                        resultado.getDouble("valorSalario"),
                        resultado.getString("descricao")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao buscar cargo: " + erro.getMessage());
        }
        return null;
    }


    public Cargo getCargoPorNome(String nomeCargo){
         String sql = "SELECT idCargo, nomeCargo, valorSalario, descricao FROM Cargo WHERE nomeCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nomeCargo);

            try (ResultSet resultado = pstmt.executeQuery()) {
                if (resultado.next()) {
                    return new Cargo(
                        resultado.getInt("idCargo"),
                        resultado.getString("nomeCargo"),
                        resultado.getDouble("valorSalario"),
                        resultado.getString("descricao")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao buscar cargo: " + erro.getMessage());
        }
        return null;
    }

    public List<Cargo> listarTodos() {
        String sql = "SELECT idCargo, nomeCargo, valorSalario, descricao FROM Cargo";
        List<Cargo> cargos = new ArrayList<>();

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet resultado = pstmt.executeQuery()) {

            while (resultado.next()) {
                cargos.add(new Cargo(
                    resultado.getInt("idCargo"),
                    resultado.getString("nomeCargo"),
                    resultado.getDouble("valorSalario"),
                    resultado.getString("descricao")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar cargos: " + e.getMessage(), e);
        }
        return cargos;
    }

    public boolean deletarCargo(int idCargo) {
        String sql = "DELETE FROM Cargo WHERE idCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idCargo);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao deletar cargo: " + erro.getMessage(), erro);
        }
    }

    public boolean editarNomeCargo(int idCargo, String novoNome) {
        String sql = "UPDATE Cargo SET nomeCargo = ? WHERE idCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, novoNome);
            pstmt.setInt(2, idCargo);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao editar o nome do cargo: " + erro.getMessage(), erro);
        }
    }

    public boolean editarDescricaoCargo(int idCargo, String novaDescricao) {
        String sql = "UPDATE Cargo SET descricao = ? WHERE idCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, novaDescricao);
            pstmt.setInt(2, idCargo);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao editar a descrição do cargo: " + erro.getMessage(), erro);
        }
    }

    public boolean editarSalarioCargo(int idCargo, double novoSalario) {
        String sql = "UPDATE Cargo SET valorSalario = ? WHERE idCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, novoSalario);
            pstmt.setInt(2, idCargo);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao editar o salário do cargo: " + erro.getMessage(), erro);
        }
    }
    public static void main(String[] args) {
    }
}