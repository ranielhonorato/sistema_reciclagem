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
        String sql = "insert into db_sistema_reciclagem.tb_cliente (nome,email) values (?,?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco de dados não pode ser nula!");
            }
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

                String sqlPessoaJuridica = "insert into db_sistema_reciclagem.tb_pessoa_juridica (cnpj,cliente_id) values (?,?)";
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
                conexao.rollback();
                System.out.println("Erro ao salvar, processo desfeito: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }

    @Override
    public PessoaJuridica buscarPorId(Integer id) {
        PessoaJuridica pj = new PessoaJuridica();

        String tabela = "tb_pessoa_juridica";
        if (ValidadorDadosUtil.verificarIdBancoDados(id, tabela) == false) {
            return null;
        }

        String sql = "SELECT * FROM tb_pessoa_juridica";
        try (Connection conexao = ConexaoBanco.obterConexao()) {
            try (PreparedStatement stm = conexao.prepareStatement(sql)) {
                stm.setInt(1, id);
                try (ResultSet rs = stm.executeQuery()) {
                    if (rs.next()) {
                        Integer idEncontrado = rs.getInt("id");
                        String nome = rs.getString("nome");
                        String cnpj = rs.getString("cnpj");
                        String numeroTelefone = rs.getString("telefone");
                        String email = rs.getString("email");
                        String rua = rs.getString("rua");
                        String bairro = rs.getString("bairro");
                        String cep = rs.getString("cep");

                        Telefone telefone = new Telefone(numeroTelefone);
                        Endereco endereco = new Endereco(rua, bairro, cep);

                        pj = new PessoaJuridica(idEncontrado, nome, cnpj, pj.adicionarTelefone(telefone), email, endereco);

                    }

                } catch (Exception e) {
                    System.out.println("Erro ao buscar dados na tabela: " + e.getMessage());
                }

            } catch (Exception e) {
                System.out.println("Erro na consulta: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Erro ao tentar conectar com o banco: " + e.getMessage());
        }

        return pj;
    }

    @Override
    public boolean deletarPorId(Integer id) {
        String tabela = "tb_pessoa_juridica";
        if (ValidadorDadosUtil.verificarIdBancoDados(id, tabela) == false) {
            return false;
        }

        String sql = "DELETE * FROM tb_pessoa_juridica WHERE id = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new SQLException("Erro ao conectar com o banco de dados.");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {
                stm.setInt(1, id);
                stm.executeQuery();

                System.out.println("Cliente com ID: " + id + " excluido com sucesso!");

            } catch (Exception e) {
                System.out.println("Erro na consulta: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }

        return true;
    }

    public List<PessoaJuridica> listar() {
        PessoaJuridica pj = new PessoaJuridica();
        List<PessoaJuridica> listaPj = new ArrayList<>();

        String sql = "SELECT * FROM tb_pessoa_juridica";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new SQLException("Erro ao conectar com o banco de dados.");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {
                ResultSet rs = stm.executeQuery();

                if (rs.next() != false) {
                    Integer id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String cnpj = rs.getString("cnpj");
                    String email = rs.getString("email");
                    String numeroTelefone = rs.getString("telefone");
                    String rua = rs.getString("rua");
                    String bairro = rs.getString("bairro");
                    String cep = rs.getString("cep");

                    Telefone telefone = new Telefone(numeroTelefone);
                    Endereco endereco = new Endereco(rua, bairro, cep);
                    pj = new PessoaJuridica(id, nome, cnpj, pj.adicionarTelefone(telefone), email, endereco);
                    listaPj.add(pj);
                }

            } catch (Exception e) {
                System.out.println("Erro na consulta: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }

        return listaPj;
    }
}