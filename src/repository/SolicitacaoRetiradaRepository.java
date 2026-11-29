package repository;

import conexao.ConexaoBanco;
import entities.MaterialSolicitado;
import entities.SolicitacaoRetirada;
import entities.Classificadores.StatusSolicitacaoRetirada;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SolicitacaoRetiradaRepository {
    public int salvar(SolicitacaoRetirada solicitacao) {
        String sqlSolicitacao = "INSERT INTO tb_solicitacao_retirada "
                + "(cliente_id, endereco_retirada, data_retirada, data_abertura, status) "
                + "VALUES (?, ?, ?, ?, ?)";
        String sqlMaterial = "INSERT INTO tb_solicitacao_retirada_material "
                + "(solicitacao_id, tipo_material, quantidade_kg) VALUES (?, ?, ?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            conexao.setAutoCommit(false);
            try (PreparedStatement inserirSolicitacao = conexao.prepareStatement(
                    sqlSolicitacao, Statement.RETURN_GENERATED_KEYS)) {
                inserirSolicitacao.setInt(1, solicitacao.getClienteId());
                inserirSolicitacao.setString(2, solicitacao.getEnderecoRetirada());
                inserirSolicitacao.setDate(3, Date.valueOf(solicitacao.getDataRetirada()));
                inserirSolicitacao.setDate(4, Date.valueOf(solicitacao.getDataAbertura()));
                inserirSolicitacao.setString(5, solicitacao.getStatus().name());
                inserirSolicitacao.executeUpdate();

                int idSolicitacao;
                try (ResultSet chaves = inserirSolicitacao.getGeneratedKeys()) {
                    if (!chaves.next()) {
                        throw new SQLException("O banco não retornou o ID da solicitação criada.");
                    }
                    idSolicitacao = chaves.getInt(1);
                }

                try (PreparedStatement inserirMaterial = conexao.prepareStatement(sqlMaterial)) {
                    for (MaterialSolicitado material : solicitacao.getMateriais()) {
                        inserirMaterial.setInt(1, idSolicitacao);
                        inserirMaterial.setString(2, material.getTipo());
                        inserirMaterial.setBigDecimal(3, material.getPesoKg());
                        inserirMaterial.addBatch();
                    }
                    inserirMaterial.executeBatch();
                }

                conexao.commit();
                solicitacao.setId(idSolicitacao);
                return idSolicitacao;
            } catch (SQLException erro) {
                rollback(conexao, erro);
                throw erro;
            }
        } catch (SQLException erro) {
            throw new IllegalStateException("Erro ao salvar solicitação de retirada: " + erro.getMessage(), erro);
        }
    }

    public List<SolicitacaoRetirada> listarPorCliente(int clienteId) {
        return consultar("WHERE s.cliente_id = ?", clienteId);
    }

    public List<SolicitacaoRetirada> listarAbertas() {
        return consultar("WHERE s.status IN ('ABERTA', 'EM_ANALISE', 'AGENDADA')", null);
    }

    public boolean atualizarStatus(int solicitacaoId, StatusSolicitacaoRetirada status) {
        String sql = "UPDATE tb_solicitacao_retirada SET status = ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                comando.setString(1, status.name());
                comando.setInt(2, solicitacaoId);
                return comando.executeUpdate() > 0;
            }
        } catch (SQLException erro) {
            throw new IllegalStateException("Erro ao atualizar status da solicitação: " + erro.getMessage(), erro);
        }
    }

    private List<SolicitacaoRetirada> consultar(String filtro, Integer clienteId) {
        String sql = "SELECT s.id, s.cliente_id, s.endereco_retirada, s.data_retirada, "
                + "s.data_abertura, s.status, m.tipo_material, m.quantidade_kg "
                + "FROM tb_solicitacao_retirada s "
                + "LEFT JOIN tb_solicitacao_retirada_material m ON m.solicitacao_id = s.id "
                + filtro + " ORDER BY s.data_abertura DESC, s.id DESC, m.id";
        Map<Integer, SolicitacaoRetirada> solicitacoes = new LinkedHashMap<>();

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                if (clienteId != null) {
                    comando.setInt(1, clienteId);
                }

                try (ResultSet resultado = comando.executeQuery()) {
                    while (resultado.next()) {
                        int id = resultado.getInt("id");
                        SolicitacaoRetirada solicitacao = solicitacoes.get(id);
                        if (solicitacao == null) {
                            solicitacao = new SolicitacaoRetirada(
                                    id,
                                    resultado.getInt("cliente_id"),
                                    resultado.getString("endereco_retirada"),
                                    resultado.getDate("data_retirada").toLocalDate(),
                                    resultado.getDate("data_abertura").toLocalDate(),
                                    StatusSolicitacaoRetirada.valueOf(resultado.getString("status")));
                            solicitacoes.put(id, solicitacao);
                        }

                        String tipoMaterial = resultado.getString("tipo_material");
                        if (tipoMaterial != null) {
                            solicitacao.adicionarMaterial(new MaterialSolicitado(
                                    tipoMaterial, resultado.getBigDecimal("quantidade_kg")));
                        }
                    }
                }
            }
        } catch (SQLException erro) {
            throw new IllegalStateException("Erro ao consultar solicitações de retirada: " + erro.getMessage(), erro);
        }

        return new ArrayList<>(solicitacoes.values());
    }

    private void rollback(Connection conexao, SQLException erroOriginal) {
        try {
            conexao.rollback();
        } catch (SQLException erroRollback) {
            erroOriginal.addSuppressed(erroRollback);
        }
    }
}
