package repository;

import conexao.ConexaoBanco;
import entities.PessoaFisica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PessoaFisicaRepository {
    private TelefoneRepository telefoneRepository;
    private EnderecoRepository enderecoRepository = new EnderecoRepository();

    public void inserirCliente(PessoaFisica pf) {
        String sql = "insert into db_sistema_reciclagem.tb_cliente (nome, email,cpf) values (?,?,?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement stm = conexao.prepareStatement(sql)) {

                stm.setString(1, pf.getNome());
                stm.setString(2, pf.getEmail());
                stm.setString(3, pf.getCpf());

                stm.execute();

                ResultSet rs = stm.getGeneratedKeys();
                int idGerado = 0;
                if (rs.next()) {
                    idGerado = rs.getInt(1);
                }

                telefoneRepository.inserirTelefoneCliente(pf.getTelefone(), idGerado, null, conexao);
                enderecoRepository.inserirEndereco(pf.getEndereco(), idGerado, null, conexao);
                conexao.commit();

                System.out.println("Cliente salvo com sucesso!");
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
