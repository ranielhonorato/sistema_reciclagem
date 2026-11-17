package repository;

import conexao.ConexaoBanco;
import entities.Cargo;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import service.CargoService;
import service.EnderecoFuncionarioService;

public class FuncionarioRepository {
    EnderecoFuncionarioService enderFunSer = new EnderecoFuncionarioService();
    CargoService carSer = new CargoService();
    
    public FuncionarioRepository() {}

    public int cadastrarFuncionario(Connection conn, Funcionario funcionario, EnderecoFuncionario endereco, Cargo cargo) {
        String sql = "INSERT INTO Funcionario (nomeCompleto, cpf, matricula, idEndereco, idCargo) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, funcionario.getNomeCompleto());
            pstmt.setString(2, funcionario.getCpf());
            pstmt.setString(3, funcionario.getMatricula());
            pstmt.setInt(4, endereco.getIdEndereco());
            pstmt.setInt(5, cargo.getIdCargo());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    funcionario.setIdFuncionario(id);
                    return(id);
                }
            }
            throw new RuntimeException("Não foi possível obter o ID gerado pelo banco");

        } catch (SQLException e) {
            System.err.println("Erro ao inserir dados no banco: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar funcionário no banco", e);
        }
    }

    
    public Funcionario getFuncionario(int idFuncionario) {
        String sql = "SELECT idFuncionario, nomeCompleto, cpf, matricula, idEndereco, idCargo FROM Funcionario WHERE idFuncionario = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idFuncionario);

            try (ResultSet resultado = pstmt.executeQuery()) {
                if (resultado.next()) {
                    return new Funcionario(
                        resultado.getInt("idFuncionario"),
                        resultado.getString("nomeCompleto"),
                        resultado.getString("cpf"),
                        resultado.getString("matricula"),
                        enderFunSer.getEnderecoFuncionario(resultado.getInt("idEndereco")),
                        carSer.getCargoPorID(resultado.getInt("idCargo"))
                        );
                    }
                }
            } catch (SQLException erro) {
                throw new RuntimeException("Erro ao buscar as informações do funcionário: " + erro.getMessage());
            }
            return null;
    }


    public List<Funcionario> listarTodos() {
        String sql = "SELECT idFuncionario, nomeCompleto, cpf, matricula, idEndereco, idCargo FROM Funcionario";
        List<Funcionario> funcionarios = new ArrayList<>();

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet resultado = pstmt.executeQuery()) {

            while (resultado.next()) {
                funcionarios.add(new Funcionario(
                    resultado.getInt("idFuncionario"),
                    resultado.getString("nomeCompleto"),
                    resultado.getString("cpf"),
                    resultado.getString("matricula"),
                    enderFunSer.getEnderecoFuncionario(resultado.getInt("idEndereco")),
                    carSer.getCargoPorID(resultado.getInt("idCargo"))
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar funcionarios: " + e.getMessage(), e);
        }
        return funcionarios;
    }


    public boolean deletarFuncionarios(int idFuncionario) {
        String sql = "DELETE FROM Funcionario WHERE idFuncionario = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idFuncionario);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao deletar funcionario: " + erro.getMessage(), erro);
        }
    }


    public boolean editarCampo(int idFuncionario, String coluna, Object valor) {
        Set<String> colunasPermitidas = Set.of(
            "nomeCompleto", "cpf"
        );
        if (!colunasPermitidas.contains(coluna)) {
            throw new IllegalArgumentException("Coluna inválida: " + coluna);
        }

        String sql = "UPDATE Funcionario SET " + coluna + " = ? WHERE idFuncionario = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setObject(1, valor);
            pstmt.setInt(2, idFuncionario);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao editar " + coluna + ": " + erro.getMessage(), erro);
        }
    }
}
