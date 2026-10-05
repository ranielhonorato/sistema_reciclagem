package repository;

import entities.Telefone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class TelefoneRepository {
    private Telefone telefone = new Telefone();

    public void inserirTelefoneCliente(Telefone telefone, Integer idPessoaFisica, Integer idPessoaJuridica, Connection conexao) {

        String sql = "insert into db_sistema_reciclagem.tb_telefone (numero, id_pessoa_fisica, id_pessoa_juridica) values (?, ?, ?)";
        try (PreparedStatement stm = conexao.prepareStatement(sql)) {

            stm.setString(1, telefone.getNumero());

            if (idPessoaFisica != null) {
                stm.setInt(2, idPessoaFisica);
            } else {
                stm.setNull(2, Types.INTEGER);
            }

            if (idPessoaJuridica != null) {
                stm.setInt(2, idPessoaJuridica);
            } else {
                stm.setNull(2, Types.INTEGER);
            }

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
