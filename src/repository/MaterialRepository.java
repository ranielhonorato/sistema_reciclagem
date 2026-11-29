package repository;

import conexao.ConexaoBanco;
import entities.Material;
import entities.Classificadores.StatusMaterial;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaterialRepository {

    public int salvar(Material material, Integer osEntradaId, Connection conexao) throws SQLException {
        String sql = "INSERT INTO tb_material (tipo, peso_kg, status, ordem_servico_entrada_id) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stm.setString(1, material.getTipo());
            stm.setDouble(2, material.getPesoKg());
            stm.setString(3, material.getStatus().name());

            if (osEntradaId != null) {
                stm.setInt(4, osEntradaId);
            } else {
                stm.setNull(4, Types.INTEGER);
            }

            stm.executeUpdate();

            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    int idGerado = rs.getInt(1);
                    material.setIdMaterial(idGerado);
                    return idGerado;
                }
            }
            throw new SQLException("Não foi possível obter o ID do material inserido.");
        }
    }

    public List<Material> listarPorStatus(StatusMaterial status) {
        String sql = "SELECT id, tipo, peso_kg, status FROM tb_material WHERE status = ?";
        List<Material> materiais = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {
                stm.setString(1, status.name());

                try (ResultSet rs = stm.executeQuery()) {
                    while (rs.next()) {
                        Material material = new Material(
                                rs.getString("tipo"),
                                rs.getDouble("peso_kg")
                        );
                        material.setIdMaterial(rs.getInt("id"));
                        material.setStatus(StatusMaterial.valueOf(rs.getString("status")));
                        materiais.add(material);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar materiais por status: " + e.getMessage(), e);
        }
        return materiais;
    }

    public List<Material> listarTodos() {
        String sql = "SELECT id, tipo, peso_kg, status FROM tb_material ORDER BY id";
        List<Material> materiais = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql);
                 ResultSet rs = stm.executeQuery()) {

                while (rs.next()) {
                    Material material = new Material(
                            rs.getString("tipo"),
                            rs.getDouble("peso_kg")
                    );
                    material.setIdMaterial(rs.getInt("id"));
                    material.setStatus(StatusMaterial.valueOf(rs.getString("status")));
                    materiais.add(material);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar materiais: " + e.getMessage(), e);
        }
        return materiais;
    }

    public int atualizarStatusEmLote(StatusMaterial statusAtual, StatusMaterial novoStatus) {
        String sql = "UPDATE tb_material SET status = ? WHERE status = ?";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            if (conexao == null) {
                throw new IllegalStateException("A conexão com o banco não pode ser nula.");
            }

            try (PreparedStatement stm = conexao.prepareStatement(sql)) {
                stm.setString(1, novoStatus.name());
                stm.setString(2, statusAtual.name());
                return stm.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar status dos materiais: " + e.getMessage(), e);
        }
    }

    public void marcarComoVendido(int materialId, int osVendaId, Connection conexao) throws SQLException {
        String sql = "UPDATE tb_material SET status = ?, ordem_servico_venda_id = ? WHERE id = ?";

        try (PreparedStatement stm = conexao.prepareStatement(sql)) {
            stm.setString(1, StatusMaterial.VENDIDO.name());
            stm.setInt(2, osVendaId);
            stm.setInt(3, materialId);
            stm.executeUpdate();
        }
    }
}
