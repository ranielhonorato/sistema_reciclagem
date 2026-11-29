package repository;

import conexao.ConexaoBanco;
import entities.Material;
import entities.OrdemServico;
import entities.Classificadores.StatusOs;
import entities.Classificadores.TipoOs;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemServicoRepository {

    private final MaterialRepository materialRepository;

    public OrdemServicoRepository() {
        this(new MaterialRepository());
    }

    public OrdemServicoRepository(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    public int salvar(OrdemServico os) {
        String sql = "INSERT INTO tb_ordem_servico (cliente_id, tipo, status, data_abertura, data_conclusao) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            conexao.setAutoCommit(false);
            try (PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stm.setInt(1, os.getEnvolvido().getIdPessoa());
                stm.setString(2, os.getTipo().name());
                stm.setString(3, os.getStatus().name());
                stm.setDate(4, Date.valueOf(os.getDataAbertura()));

                if (os.getDataConclusao() != null) {
                    stm.setDate(5, Date.valueOf(os.getDataConclusao()));
                } else {
                    stm.setNull(5, Types.DATE);
                }

                stm.executeUpdate();

                int idOs;
                try (ResultSet rs = stm.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("O banco não retornou o ID da Ordem de Serviço.");
                    }
                    idOs = rs.getInt(1);
                }

                os.setIdOs(idOs);

                for (Material material : os.getMateriais()) {
                    if (os.getTipo() == TipoOs.VENDA_MATERIAL) {
                        materialRepository.marcarComoVendido(material.getIdMaterial(), idOs, conexao);
                    } else {
                        materialRepository.salvar(material, idOs, conexao);
                    }
                }

                conexao.commit();
                return idOs;

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar Ordem de Serviço: " + e.getMessage(), e);
        }
    }

    public void concluirColeta(int idOs, List<Material> materiaisRecolhidos) {
        String sqlUpdateOs = "UPDATE tb_ordem_servico SET status = ?, data_conclusao = ? WHERE id = ? AND status = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            conexao.setAutoCommit(false);
            try (PreparedStatement stm = conexao.prepareStatement(sqlUpdateOs)) {
                stm.setString(1, StatusOs.CONCLUIDA.name());
                stm.setDate(2, Date.valueOf(LocalDate.now()));
                stm.setInt(3, idOs);
                stm.setString(4, StatusOs.ABERTA.name());

                int linhas = stm.executeUpdate();
                if (linhas == 0) {
                    throw new IllegalStateException("OS #" + idOs + " não encontrada ou não está ABERTA.");
                }

                for (Material material : materiaisRecolhidos) {
                    materialRepository.salvar(material, idOs, conexao);
                }

                conexao.commit();
            } catch (SQLException | IllegalStateException e) {
                conexao.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao concluir coleta da OS #" + idOs + ": " + e.getMessage(), e);
        }
    }

    public List<String> listarResumoTodas() {
        String sql = "SELECT os.id, c.nome AS cliente, os.tipo, os.status, os.data_abertura, os.data_conclusao "
                + "FROM tb_ordem_servico os "
                + "JOIN tb_cliente c ON os.cliente_id = c.id "
                + "ORDER BY os.id DESC";
        List<String> resumo = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql);
                 ResultSet rs = stm.executeQuery()) {

                while (rs.next()) {
                    Date conclusao = rs.getDate("data_conclusao");
                    String linha = String.format(
                            "OS #%d | Cliente: %s | Tipo: %s | Status: %s | Abertura: %s | Conclusão: %s",
                            rs.getInt("id"),
                            rs.getString("cliente"),
                            rs.getString("tipo"),
                            rs.getString("status"),
                            rs.getDate("data_abertura").toLocalDate(),
                            conclusao != null ? conclusao.toLocalDate() : "Em aberto"
                    );
                    resumo.add(linha);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar Ordens de Serviço: " + e.getMessage(), e);
        }
        return resumo;
    }
}
