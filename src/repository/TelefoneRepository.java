package repository;

import entities.Pessoa;
import entities.PessoaFisica;
import entities.PessoaJuridica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class TelefoneRepository {    
   
    public void salvar(Pessoa pessoa, Integer id, Connection conexao) throws SQLException {

        String sql = "insert into db_sistema_reciclagem.tb_telefone (telefone, id_pessoa_fisica, id_pessoa_juridica) values (?, ?, ?)";
        try (PreparedStatement stm = conexao.prepareStatement(sql)) {

            stm.setString(1, pessoa.getTelefone().getNumero());

            if (pessoa instanceof PessoaFisica) {
                stm.setInt(2, id);
            } else {
                stm.setNull(2, Types.INTEGER);
            }

            if (pessoa instanceof PessoaJuridica) {
                stm.setInt(3, id);
            } else {
                stm.setNull(3, Types.INTEGER);
            }

            stm.executeUpdate();
        }
    }
}
