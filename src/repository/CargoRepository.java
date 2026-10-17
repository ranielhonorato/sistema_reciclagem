package repository;

import conexao.ConexaoBanco;
import entities.Cargo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.ValidadorClienteUtil;

public class CargoRepository {
    
    public void cadastrar(Cargo cargo) {
        String sql = "INSERT INTO Cargo (nomeCargo, valorSalario, descricao) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, cargo.getNomeCargo());
            pstmt.setDouble(2, cargo.getValorSalario());
            pstmt.setString(3, cargo.getDescricao());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar cargo: " + e.getMessage(), e);
        }
    }

    public List<Cargo> listarTodos() {
        String sql = "SELECT * FROM Cargo";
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

    public Cargo getCargo(int idCargo) {
        String sql = "SELECT * FROM Cargo WHERE idCargo = ?";
        Cargo cargo = null;

        try (Connection conn = ConexaoBanco.obterConexao()) {
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, idCargo);

                try (ResultSet resultado = pstmt.executeQuery()) {
                    if (resultado.next()) {
                        int idResgatado = resultado.getInt("idCargo");
                        String nome = resultado.getString("nomeCargo");
                        double valorSalario = resultado.getDouble("valorSalario");
                        String descricao = resultado.getString("descricao");
                        
                        cargo = new Cargo(idResgatado, nome, valorSalario, descricao);
                        return cargo;
                    }

                } catch (SQLException erro) {
                    System.err.println("Erro ao tentar selecionar o cargo: " + erro.getMessage());
                }

            } catch (SQLException erro) {
                System.err.println("Erro ao tentar selecionar o cargo: " + erro.getMessage());
            }
        } catch (SQLException erro) {
            System.err.println("Erro na conexão. " + erro.getMessage());
        }
        if (cargo == null) {
            System.out.print("Nenhum cargo com esse ID foi encontrado.");
        }
        return cargo;
    }

    public String pesquisarCargo(int idCargo) {
        String sql = "SELECT nomeCargo FROM Cargo WHERE idCargo = ?";
        String nomeCargo = null;

        try (Connection conn = ConexaoBanco.obterConexao()){
            try (PreparedStatement pstmt = conn.prepareStatement(sql)){
                pstmt.setInt(1, idCargo);

                try (ResultSet resultado = pstmt.executeQuery()) {
                    if (resultado.next()) {
                        nomeCargo = resultado.getString("nomeCargo");
                    } 

                } catch (SQLException erro) {
                System.err.print("Erro: " + erro.getMessage());
            }

            } catch (SQLException erro) {
                System.err.print("Erro: " + erro.getMessage());
            }

        } catch (SQLException erro) {
            System.err.print("Erro na conexao. " + erro.getMessage());
        }

        return nomeCargo;
    }


    public void deletarCargo(int idCargo){
        String nomeCargo = pesquisarCargo(idCargo);

        if (ValidadorClienteUtil.isString(nomeCargo) == false){
            System.out.print("Não há nenhum cargo com esse id.");
            return;
        }
        String sql = "DELETE FROM Cargo WHERE idCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao()) {
            try (PreparedStatement pstmt = conn.prepareStatement(sql)){
                pstmt.setInt(1, idCargo);

                int linhasAfetadas = pstmt.executeUpdate();

                if (linhasAfetadas > 0) {
                    System.out.printf("O cargo de %s foi deletado com sucesso!", nomeCargo);
                }

            }
        } catch (SQLException erro) {
            System.err.print("Erro na conexão. " + erro.getMessage());
        }
    }


    public void editarNomeCargo(int idCargo, String novoNome) {
        String sql = "UPDATE Cargo SET nomeCargo = ? WHERE idCargo = ?";

        try (Connection conn = ConexaoBanco.obterConexao()) {
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, novoNome);

                int linhasAfetadas = pstmt.executeUpdate();

                if (linhasAfetadas > 0) {
                    System.out.print("Cargo Editado com sucesso");
                } else {
                    System.out.printf("Nenhum cargo com o ID %s foi encontrado.", idCargo);
                }
            } catch (SQLException erro){
                System.out.println("Erro ao atualizar o nome do cargo. " + erro.getMessage());
            }
        } catch (SQLException erro) {
            System.out.println("Erro na conexão. " + erro.getMessage());
        }
    }
}
