package repository;

import conexao.ConexaoBanco;
import entities.Endereco;
import entities.Pessoa;
import entities.PessoaFisica;
import entities.Telefone;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PessoaFisicaRepository {
    private final TelefoneRepository telefoneRepository;
    private final EnderecoRepository enderecoRepository;

    public PessoaFisicaRepository(TelefoneRepository telefoneRepository, EnderecoRepository enderecoRepository) {
        this.telefoneRepository = telefoneRepository;
        this.enderecoRepository = enderecoRepository;
    }

    public void salvar(PessoaFisica pf) {
        String sql = "insert into tb_pessoa_fisica (nome, data_nascimento, email,cpf) values (?,?,?,?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                stm.setString(1, pf.getNome());
                stm.setDate(2, Date.valueOf(pf.getDataNascimento()));
                stm.setString(3, pf.getEmail());
                stm.setString(4, pf.getCpf());

                stm.executeUpdate();

                int idGerado = 0;
                try (ResultSet rs = stm.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGerado = rs.getInt(1);
                    }
                }

                telefoneRepository.salvar(pf, idGerado, conexao);
                enderecoRepository.salvar(pf, idGerado, conexao);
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

    public void deletarPessoaFisica(Integer id) {

        String sql = "DELETE FROM tb_pessoa_fisica WHERE id = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }
            try (PreparedStatement stm = conexao.prepareStatement(sql)) {

                stm.setInt(1, id);
                stm.executeUpdate();

                System.out.println("Excluído com sucesso! ");

            } catch (SQLException e) {
                System.out.println("Erro no statment: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }

    public PessoaFisica buscarPorId(Integer id) {
        PessoaFisica pf = new PessoaFisica();
        Endereco endereco = new Endereco();
        Telefone telefone = new Telefone();

        String sql = "select * from tb_pessoa_fisica join tb_telefone on tb_pessoa_fisica.id = tb_telefone.id_pessoa_fisica join tb_endereco on tb_pessoa_fisica.id = tb_endereco.id_pessoa_fisica where tb_pessoa_fisica.id = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco de dados não pode ser nula!");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {

                stm.setInt(1, id);
                try (ResultSet result = stm.executeQuery()) {
                        if (result.next()) {
                            Integer idBuscado = result.getInt("id");
                            String nome = result.getString("nome");
                            LocalDate dataNascimento = result.getDate("data_nascimento").toLocalDate();
                            String cpf = result.getString("cpf");
                            String numeroTelefone = result.getString("telefone");
                            String email = result.getString("email");
                            String rua = result.getString("rua");
                            String bairro = result.getString("bairro");
                            String cep = result.getString("cep");

                            telefone = new Telefone(numeroTelefone);
                            endereco = new Endereco(rua, bairro, cep);
                            pf = new PessoaFisica(idBuscado, nome, dataNascimento, cpf, telefone, email, endereco);
                        }
                } catch (SQLException e) {
                System.out.println("Erro na consulta: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Erro no statment: " + e.getMessage());
        }
    } catch (SQLException e){
        System.out.println("Erro conexão: " + e.getMessage());
    } return pf;
    }

    public List<Pessoa> listarPessoasFisica() {
        List<Pessoa> listaPessoaFisica = new ArrayList<>();
        String sql = "SELECT tb_pessoa_fisica.id AS id_pessoa_fisica, nome, data_nascimento, cpf, email, telefone, rua, bairro, cep "
                +
                "FROM tb_pessoa_fisica " +
                "JOIN tb_telefone ON tb_pessoa_fisica.id = tb_telefone.id_pessoa_fisica " +
                "JOIN tb_endereco ON tb_pessoa_fisica.id = tb_endereco.id_pessoa_fisica";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco de dados não pode ser nula!");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {

                try (ResultSet result = stm.executeQuery()) {

                    while (result.next()) {
                        int id = result.getInt("id_pessoa_fisica");
                        String nome = result.getString("nome");
                        LocalDate dataNascimento = result.getDate("data_nascimento").toLocalDate();
                        String cpf = result.getString("cpf");
                        String numeroTelefone = result.getString("telefone");
                        String email = result.getString("email");
                        String rua = result.getString("rua");
                        String bairro = result.getString("bairro");
                        String cep = result.getString("cep");

                        Endereco endereco = new Endereco(rua, bairro, cep);
                        Telefone telefone = new Telefone(numeroTelefone);
                        PessoaFisica pf = new PessoaFisica(nome, dataNascimento, cpf, telefone, email, endereco);
                        listaPessoaFisica.add(pf);
                    }

                } catch (SQLException e) {
                    System.out.println("Erro na consulta: " + e.getMessage());
                }
            } catch (SQLException e) {
                System.out.println("Erro no statment: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Erro conexão: " + e.getMessage());
        }
        return listaPessoaFisica;
    }
}
