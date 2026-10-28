package repository;

import entities.Pessoa;
import entities.PessoaFisica;
import entities.PessoaJuridica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class EnderecoRepository {

    public void salvar(Pessoa pessoa, Integer id, Connection conexao) throws SQLException {

        String sql = "insert into db_sistema_reciclagem.tb_endereco (rua,bairro,cep, id_pessoa_fisica,id_pessoa_juridica) values (?,?,?,?,?)";
        try (PreparedStatement stm = conexao.prepareStatement(sql)) {

            stm.setString(1, pessoa.getEndereco().getRua());
            stm.setString(2, pessoa.getEndereco().getBairro());
            stm.setString(3, pessoa.getEndereco().getCep());

            if (pessoa instanceof PessoaFisica) {
                stm.setInt(4, id);
            } else {
                stm.setNull(4, Types.INTEGER);
            }

            if (pessoa instanceof PessoaJuridica) {
                stm.setInt(5, id);
            } else {
                stm.setNull(5, Types.INTEGER);
            }

            stm.executeUpdate();
        }
    }
}
