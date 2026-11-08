package repository;

import conexao.ConexaoBanco;
import entities.Endereco;
import entities.PessoaJuridica;
import entities.Telefone;
import util.ValidadorDadosUtil;

import java.sql.*;

public class PessoaJuridicaRepository implements IPessoaRepository<PessoaJuridica> {
    private final TelefoneRepository telefoneRepository;
    private final EnderecoRepository enderecoRepository;

    public PessoaJuridicaRepository(TelefoneRepository telefoneRepository, EnderecoRepository enderecoRepository) {
        this.telefoneRepository = telefoneRepository;
        this.enderecoRepository = enderecoRepository;
    }

    @Override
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

                int idGerado = 0;
                try (ResultSet rs = stm.getGeneratedKeys()) {
                    if (rs.next()) {
                        idGerado = rs.getInt(1);
                    }
                }

                telefoneRepository.salvar(pj, idGerado, conexao);
                enderecoRepository.salvar(pj, idGerado, conexao);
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
        Telefone telefone = new Telefone();
        Endereco endereco = new Endereco();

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
                        String cpnj = rs.getString("cnpj");
                        String numeroTelefone = rs.getString("telefone");
                        String email = rs.getString("email");
                        String rua = rs.getString("rua");
                        String bairro = rs.getString("bairro");
                        String cep = rs.getString("cep");

                        telefone = new Telefone(numeroTelefone);
                        endereco = new Endereco(rua, bairro, cep);
                        pj = new PessoaJuridica(idEncontrado, nome, cpnj, telefone, email, endereco);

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
}
