package repository;

import conexao.ConexaoBanco;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import entities.Telefone;

import java.sql.*;
import java.time.LocalDate;

public class PessoaJuridicaRepository {
    private final TelefoneRepository telefoneRepository;
    private final EnderecoRepository enderecoRepository;

    public PessoaJuridicaRepository(TelefoneRepository telefoneRepository, EnderecoRepository enderecoRepository) {
        this.telefoneRepository = telefoneRepository;
        this.enderecoRepository = enderecoRepository;
    }

    public void salvar(PessoaJuridica pj) {
        String sql = "insert into db_sistema_reciclagem.tb_pessoa_juridica (nome, email,cnpj) values (?,?,?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco de dados não pode ser nula!");
            }
            conexao.setAutoCommit(false);

            try (PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stm.setString(1, pj.getNome());
                stm.setString(2, pj.getEmail());
                stm.setString(3, pj.getCnpj());

                stm.executeUpdate();

                ResultSet rs = stm.getGeneratedKeys();
                int idGerado = 0;
                if (rs.next()) {
                    idGerado = rs.getInt(1);
                }

                telefoneRepository.salvar(pj.getTelefone(), null, idGerado, conexao);
                enderecoRepository.salvar(pj.getEndereco(), null, idGerado, conexao);
                conexao.commit();
                System.out.println("Cliente salvo com sucesso!");

            } catch (SQLException e) {
                conexao.rollback();
                System.out.println("Erro ao salvar, processo desfeito: " + e.getMessage());
            }


        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }
}

