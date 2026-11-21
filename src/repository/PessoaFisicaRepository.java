package repository;

import conexao.ConexaoBanco;
import entities.Endereco;
import entities.PessoaFisica;
import entities.Telefone;
import util.ValidadorDadosUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PessoaFisicaRepository implements IPessoaRepository<PessoaFisica> {
    private final TelefoneRepository telefoneRepository;
    private final EnderecoRepository enderecoRepository;

    public PessoaFisicaRepository(TelefoneRepository telefoneRepository, EnderecoRepository enderecoRepository) {
        this.telefoneRepository = telefoneRepository;
        this.enderecoRepository = enderecoRepository;
    }

    @Override
    public void salvar(PessoaFisica pf) {
        String sql = "insert into tb_cliente (nome,email) values (?,?)";
        try (Connection conexao = ConexaoBanco.obterConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                stm.setString(1, pf.getNome());
                stm.setString(2, pf.getEmail());
                stm.executeUpdate();

                int idCliente = 0;
                try (ResultSet rs = stm.getGeneratedKeys()) {
                    if (rs.next()) {
                        idCliente = rs.getInt(1);
                    } else {
                        throw new SQLException("Não foi possível gerar o ID");
                    }
                }

                String sqlPessoaFisica = "insert into tb_pessoa_fisica (data_nascimento,cpf,cliente_id) values (?,?,?)";
                try (PreparedStatement stmPessoaFisica = conexao.prepareStatement(sqlPessoaFisica)) {
                    stmPessoaFisica.setDate(1, Date.valueOf(pf.getDataNascimento()));
                    stmPessoaFisica.setString(2, pf.getCpf());
                    stmPessoaFisica.setInt(3, idCliente);
                    stmPessoaFisica.executeUpdate();
                }

                telefoneRepository.salvar(pf, idCliente, conexao);
                enderecoRepository.salvar(pf, idCliente, conexao);
                conexao.commit();
                System.out.println("Cliente salvo com sucesso!");

            } catch (SQLException e) {

                try {
                    conexao.rollback();
                } catch (SQLException ex) {
                    System.out.println("Erro ao realizar rollback: " + ex.getMessage());
                }
                System.out.println("Erro ao salvar cliente: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }

    @Override
    public boolean deletarPorId(Integer id) {

        String tabela = "tb_cliente";
        String sql = "DELETE FROM tb_cliente WHERE id = ?";

        if (ValidadorDadosUtil.verificarIdBancoDados(id, tabela) == false) {
            return false;
        }

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {

                stm.setInt(1, id);
                stm.executeUpdate();

                System.out.println("Cliente com ID " + id + " excluído com sucesso! ");

            } catch (SQLException e) {
                System.out.println("Erro na consulta: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
        return true;
    }

    @Override
    public PessoaFisica buscarPorId(Integer id) {
        String tabela = "tb_cliente";

        if (ValidadorDadosUtil.verificarIdBancoDados(id, tabela) == false) {
            return null;
        }

        String sql = "SELECT tb_cliente.id AS id_cliente, tb_cliente.nome, tb_cliente.email, "
                + "tb_pessoa_fisica.data_nascimento, tb_pessoa_fisica.cpf, "
                + "tb_telefone.telefone, tb_endereco.rua, tb_endereco.bairro, tb_endereco.cep "
                + "FROM tb_pessoa_fisica "
                + "JOIN tb_cliente ON tb_pessoa_fisica.cliente_id = tb_cliente.id "
                + "JOIN tb_telefone ON tb_pessoa_fisica.cliente_id = tb_telefone.cliente_id "
                + "JOIN tb_endereco ON tb_pessoa_fisica.cliente_id = tb_endereco.cliente_id "
                + "WHERE tb_cliente.id = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco de dados não pode ser nula!");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {
                List<Telefone> telefones = new ArrayList<>();

                stm.setInt(1, id);
                try (ResultSet result = stm.executeQuery()) {
                    if (result.next()) {
                        Integer idBuscado = result.getInt("id_cliente");
                        String nome = result.getString("nome");
                        LocalDate dataNascimento = result.getDate("data_nascimento").toLocalDate();
                        String cpf = result.getString("cpf");
                        String email = result.getString("email");
                        String rua = result.getString("rua");
                        String bairro = result.getString("bairro");
                        String cep = result.getString("cep");
                        
                        do {
                            String numeroTelefone = result.getString("telefone");
                            if (numeroTelefone != null) {
                                telefones.add(new Telefone(numeroTelefone));
                            }
                        } while (result.next());
                        
                        Endereco endereco = new Endereco(rua, bairro, cep);
                        return new PessoaFisica(idBuscado, nome, dataNascimento, cpf, telefones, email, endereco);
                    }
                } catch (SQLException e) {
                    System.out.println("Erro ao buscar dados na tabela: " + e.getMessage());
                }
            } catch (SQLException e) {
                System.out.println("Erro na consulta: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Erro conexão: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<PessoaFisica> listar() {
        List<PessoaFisica> listapf = new ArrayList<>();
        List<Telefone> listaTelefone = new ArrayList<>();
        String sql = "SELECT tb_pessoa_fisica.id AS id_pessoa_fisica, nome, data_nascimento, cpf, email, telefone, rua, bairro, cep "
                + "FROM tb_pessoa_fisica "
                + "JOIN tb_cliente ON tb_pessoa_fisica.cliente_id = tb_cliente.id "
                + "JOIN tb_telefone ON tb_pessoa_fisica.cliente_id = tb_telefone.cliente_id "
                + "JOIN tb_endereco ON tb_pessoa_fisica.cliente_id = tb_endereco.cliente_id";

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
                        String email = result.getString("email");
                        String rua = result.getString("rua");
                        String bairro = result.getString("bairro");
                        String cep = result.getString("cep");

                        while (result.next()) {
                            String numeroTelefone = result.getString("telefone");
                            Telefone telefone = new Telefone(numeroTelefone);
                            listaTelefone.add(telefone);
                        }

                        Endereco endereco = new Endereco(rua, bairro, cep);
                        PessoaFisica pf = new PessoaFisica(id, nome, dataNascimento, cpf, listaTelefone, email,
                                endereco);

                        listapf.add(pf);
                    }

                } catch (SQLException e) {
                    System.out.println("Erro na consulta: " + e.getMessage());
                }
            } catch (SQLException e) {
                System.out.println("Erro no na consulta: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println("Erro conexão: " + e.getMessage());
        }
        return listapf;
    }
}