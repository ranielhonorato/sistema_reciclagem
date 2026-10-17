package repository;

import conexao.ConexaoBanco;
import entities.Cargo;
import entities.Endereco;
import entities.Funcionario;
import entities.Telefone;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FuncionarioRepository {
    public void cadastrarFuncionario(Funcionario funcionario, Telefone telefone, Endereco endereco, Cargo cargo) throws SQLException {
        String sql = "INSERT INTO Funcionario (nomeCompleto, cpf, salario, matricula) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = ConexaoBanco.obterConexao();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, funcionario.getNomeCompleto());
            pstmt.setString(2, funcionario.getCpf());
            pstmt.setDouble(3, funcionario.getSalario());
            pstmt.setString(4, funcionario.getMatricula());

            int linhasAfetadas = pstmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Funcionário cadastrado com sucesso!");
            }
            
            }   catch (SQLException e) {
                System.err.println("Erro ao inserir dados no banco: " + e.getMessage());
            }
        }
    }
