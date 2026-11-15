package repository;

import entities.Pessoa;
import entities.Telefone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TelefoneRepository {

    public void salvar(Pessoa pessoa, Integer id, Connection conexao) throws SQLException {

        String sql = "insert into db_sistema_reciclagem.tb_telefone (telefone, cliente_id) values (?, ?)";
        try (PreparedStatement stm = conexao.prepareStatement(sql)) {
            for (Telefone telefone : pessoa.getListaTelefones()) {
                stm.setString(1, telefone.getNumero());
                stm.setInt(2, id);
                stm.executeUpdate();
            }
        }
    }
}
