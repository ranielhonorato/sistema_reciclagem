package repository;

import conexao.ConexaoBanco;
import entities.Endereco;
import entities.PessoaJuridica;
import entities.Telefone;
import util.ValidadorDadosUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaJuridicaRepository implements IPessoaRepository<PessoaJuridica> {
    private final TelefoneRepository telefoneRepository;
    private final EnderecoRepository enderecoRepository;

    public PessoaJuridicaRepository(TelefoneRepository telefoneRepository, EnderecoRepository enderecoRepository) {
        this.telefoneRepository = telefoneRepository;
        this.enderecoRepository = enderecoRepository;
    }

    @Override
    public void salvar(PessoaJuridica pj) {
        String sql = "insert into tb_cliente (nome,email) values (?,?)";
        try (Connection conexao = ConexaoBanco.obterConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                stm.setString(1, pj.getNome());
                stm.setString(2, pj.getEmail());
                stm.executeUpdate();

                int idCliente = 0;
                try (ResultSet rs = stm.getGeneratedKeys()) {
                    if (rs.next()) {
                        idCliente = rs.getInt(1);
                    } else {
                        throw new SQLException("Não foi possível gerar o ID");
                    }
                }

                String sqlPessoaJuridica = "insert into tb_pessoa_juridica (cnpj,cliente_id) values (?,?)";
                try (PreparedStatement stmPessoaJuridica = conexao.prepareStatement(sqlPessoaJuridica)) {
                    stmPessoaJuridica.setString(1, pj.getCnpj());
                    stmPessoaJuridica.setInt(2, idCliente);
                    stmPessoaJuridica.executeUpdate();
                }

                telefoneRepository.salvar(pj, idCliente, conexao);
                enderecoRepository.salvar(pj, idCliente, conexao);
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
    public PessoaJuridica buscarPorId(Integer id) {
        String tabela = "tb_cliente";

        if (ValidadorDadosUtil.verificarIdBancoDados(id, tabela) == false) {
            return null;
        }

        String sql = "SELECT tb_cliente.id AS id_cliente, tb_cliente.nome, tb_cliente.email, "
                + "tb_pessoa_juridica.cnpj, tb_telefone.telefone, "
                + "tb_endereco.rua, tb_endereco.bairro, tb_endereco.cep "
                + "FROM tb_pessoa_juridica "
                + "JOIN tb_cliente ON tb_pessoa_juridica.cliente_id = tb_cliente.id "
                + "JOIN tb_telefone ON tb_pessoa_juridica.cliente_id = tb_telefone.cliente_id "
                + "JOIN tb_endereco ON tb_pessoa_juridica.cliente_id = tb_endereco.cliente_id "
                + "WHERE tb_cliente.id = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            List<Telefone> telefones = new ArrayList<>();

            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco de dados não pode ser nula!");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {

                stm.setInt(1, id);
                try (ResultSet result = stm.executeQuery()) {
                    if (result.next()) {
                        Integer idBuscado = result.getInt("id_cliente");
                        String nome = result.getString("nome");
                        String cnpj = result.getString("cnpj");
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
                        return new PessoaJuridica(idBuscado, nome, cnpj, telefones, email, endereco);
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
    public boolean deletarPorId(Integer id) {
        String tabela = "tb_pessoa_juridica";
        String sql = "DELETE FROM tb_pessoa_juridica WHERE id = ?";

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
    public List<PessoaJuridica> listar() {
        List<PessoaJuridica> listaPj = new ArrayList<>();
        List<Telefone> listaTelefone = new ArrayList<>();
        String sql = "SELECT tb_pessoa_juridica.id AS id_pessoa_juridica, nome, cnpj, email, telefone, rua, bairro, cep "
                + "FROM tb_pessoa_juridica "
                + "JOIN tb_cliente ON tb_pessoa_juridica.cliente_id = tb_cliente.id "
                + "JOIN tb_telefone ON tb_pessoa_juridica.cliente_id = tb_telefone.cliente_id "
                + "JOIN tb_endereco ON tb_pessoa_juridica.cliente_id = tb_endereco.cliente_id";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco de dados não pode ser nula!");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {

                try (ResultSet result = stm.executeQuery()) {

                    while (result.next()) {
                        int id = result.getInt("id_pessoa_juridica");
                        String nome = result.getString("nome");
                        String cnpj = result.getString("cnpj");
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
                        PessoaJuridica pj = new PessoaJuridica(id, nome, cnpj, listaTelefone, email, endereco);

                        listaPj.add(pj);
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
        return listaPj;
    }
}