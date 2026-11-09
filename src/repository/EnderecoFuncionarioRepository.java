package repository;

import conexao.ConexaoBanco;
import entities.EnderecoFuncionario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class EnderecoFuncionarioRepository {
    public EnderecoFuncionarioRepository(){}

     public int cadastrar(EnderecoFuncionario enderecoFuncionario) {
        String sql = "INSERT INTO EnderecoFuncionario (logradouro, numero, complemento, bairro, cidade, estado, cep) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, enderecoFuncionario.getLogradouro());
            pstmt.setString(2, enderecoFuncionario.getNumero());
            pstmt.setString(3, enderecoFuncionario.getComplemento());
            pstmt.setString(4, enderecoFuncionario.getBairro());
            pstmt.setString(5, enderecoFuncionario.getCidade());
            pstmt.setString(6, enderecoFuncionario.getEstado());
            pstmt.setString(7, enderecoFuncionario.getCep());
            pstmt.executeUpdate();

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    enderecoFuncionario.setIdEndereco(id);
                    return id;
                }
            }
            throw new RuntimeException("Não foi possível obter o ID gerado pelo banco.");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar o endereço: " + e.getMessage(), e);
        }
    }


    public EnderecoFuncionario getEndereco(int idEndereco) {
        String sql = "SELECT idEndereco, logradouro, numero, complemento, bairro, cidade, estado, cep FROM enderecofuncionario WHERE idEndereco = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idEndereco);

            try (ResultSet resultado = pstmt.executeQuery()) {
                if (resultado.next()) {
                    return new EnderecoFuncionario(
                        resultado.getInt("idEndereco"),
                        resultado.getString("logradouro"),
                        resultado.getString("numero"),
                        resultado.getString("complemento"),
                        resultado.getString("bairro"),
                        resultado.getString("cidade"),
                        resultado.getString("estado"),
                        resultado.getString("cep")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao buscar endereço: " + erro.getMessage(), erro);
        }
        return null;
    }


    public List<EnderecoFuncionario> listarTodos() {
        String sql = "SELECT idEndereco, logradouro, numero, complemento, bairro, cidade, estado, cep FROM enderecofuncionario WHERE idEndereco = ?";
        List<EnderecoFuncionario> listaDeEnderecos = new ArrayList<>();

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet resultado = pstmt.executeQuery()) {

            while (resultado.next()) {
                listaDeEnderecos.add(new EnderecoFuncionario(
                    resultado.getInt("idEndereco"),
                        resultado.getString("logradouro"),
                        resultado.getString("numero"),
                        resultado.getString("complemento"),
                        resultado.getString("bairro"),
                        resultado.getString("cidade"),
                        resultado.getString("estado"),
                        resultado.getString("cep")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar os endereços: " + e.getMessage(), e);
        }
        return listaDeEnderecos;
    }


    public boolean deletarEndereco(int idEndereco) {
        String sql = "DELETE FROM EnderecoFuncionario WHERE idEndereco = ?";

        try (Connection conn = ConexaoBanco.obterConexao();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idEndereco);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            throw new RuntimeException("Erro ao deletar o endereço: " + erro.getMessage(), erro);
        }
    }


    public boolean editarCampo(int idEndereco, String coluna, Object valor) {
    Set<String> colunasPermitidas = Set.of(
        "logradouro", "numero", "complemento", "bairro", "cidade", "estado", "cep"
    );
    if (!colunasPermitidas.contains(coluna)) {
        throw new IllegalArgumentException("Coluna inválida: " + coluna);
    }

    String sql = "UPDATE Endereco SET " + coluna + " = ? WHERE idEndereco = ?";

    try (Connection conn = ConexaoBanco.obterConexao();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setObject(1, valor);
        pstmt.setInt(2, idEndereco);
        return pstmt.executeUpdate() > 0;

    } catch (SQLException erro) {
        throw new RuntimeException("Erro ao editar " + coluna + ": " + erro.getMessage(), erro);
    }
}
}
