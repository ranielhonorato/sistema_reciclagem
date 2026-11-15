package repository;

import entities.Pessoa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EnderecoRepository {

    public void salvar(Pessoa pessoa, Integer id, Connection conexao) throws SQLException {

        String sql = "insert into db_sistema_reciclagem.tb_endereco (rua,bairro,cep,cliente_id) values (?,?,?,?)";
        try (PreparedStatement stm = conexao.prepareStatement(sql)) {

            stm.setString(1, pessoa.getEndereco().getRua());
            stm.setString(2, pessoa.getEndereco().getBairro());
            stm.setString(3, pessoa.getEndereco().getCep());
            stm.setInt(4, id);

            stm.executeUpdate();
        }
    }
}
