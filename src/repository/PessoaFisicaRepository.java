package repository;

import conexao.ConexaoBanco;
import entities.PessoaFisica;

import java.sql.*;

public class PessoaFisicaRepository {
    private final TelefoneRepository telefoneRepository;
    private final EnderecoRepository enderecoRepository;

    public PessoaFisicaRepository(TelefoneRepository telefoneRepository, EnderecoRepository enderecoRepository){
        this.telefoneRepository = telefoneRepository;
        this.enderecoRepository = enderecoRepository;
    }

    public void inserirCliente(PessoaFisica pf) {
        String sql = "insert into db_sistema_reciclagem.tb_pessoa_fisica (nome, email,cpf) values (?,?,?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                stm.setString(1, pf.getNome());
                stm.setString(2, pf.getEmail());
                stm.setString(3, pf.getCpf());

                stm.executeUpdate();

                int idGerado = 0;
                try (ResultSet rs = stm.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGerado = rs.getInt(1);
                    }
                }

                telefoneRepository.inserirTelefoneCliente(pf.getTelefone(), idGerado, null, conexao);
                enderecoRepository.inserirEndereco(pf.getEndereco(), idGerado, null, conexao);
                conexao.commit();
                System.out.println("Cliente salvo com sucesso!");

            } catch (SQLException e) {

                try {
                    conexao.rollback();
                } catch (SQLException ex) {
                    System.out.println("Erro ao realizar rollback: " + ex.getMessage());
                }
                System.out.println("erro: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }
}
