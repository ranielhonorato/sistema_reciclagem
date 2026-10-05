package repository;

import entities.Endereco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EnderecoRepository {
    private Endereco endereco = new Endereco();

    public void inserirEndereco(Endereco endereco, Integer idPessoaFisica, Integer idPessoaJuridica, Connection conexao) {

        String sql = "insert into db_sistema_reciclagem.tb_endereco (rua,bairro,cep) values (?,?,?)";
        try (PreparedStatement stm = conexao.prepareStatement(sql)) {

            stm.setString(1, endereco.getRua());
            stm.setString(2, endereco.getBairro());
            stm.setString(3, endereco.getCep());

        } catch (SQLException e) {
            System.out.println("Erro ao salvar endereco: " + e.getMessage());
        }
    }
}
