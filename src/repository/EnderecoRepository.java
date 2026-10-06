package repository;

import entities.Endereco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class EnderecoRepository {
    private Endereco endereco = new Endereco();

    public void inserirEndereco(Endereco endereco, Integer idPessoaFisica, Integer idPessoaJuridica, Connection conexao) throws SQLException {

        String sql = "insert into db_sistema_reciclagem.tb_endereco (rua,bairro,cep, id_pessoa_fisica,id_pessoa_juridica) values (?,?,?,?,?)";
        try (PreparedStatement stm = conexao.prepareStatement(sql)) {

            stm.setString(1, endereco.getRua());
            stm.setString(2, endereco.getBairro());
            stm.setString(3, endereco.getCep());

            if (idPessoaFisica != null) {
                stm.setInt(4, idPessoaFisica);
            } else {
                stm.setNull(4, Types.INTEGER);
            }
            if (idPessoaJuridica != null) {
                stm.setInt(5, idPessoaJuridica);
            } else {
                stm.setNull(5, Types.INTEGER);
            }

            stm.executeUpdate();
        }
    }
}
