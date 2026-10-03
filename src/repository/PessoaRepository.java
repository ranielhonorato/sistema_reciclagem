package repository;

import conexao.ConexaoBanco;
import entities.Pessoa;
import entities.PessoaFisica;
import entities.PessoaJuridica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PessoaRepository {

    public void inserirCliente(Pessoa pessoa) {
        String sql = "insert into db_sistema_reciclagem.tb_cliente (tipo_cliente, nome, telefone, email, cpf, cnpj) values (?,?,?,?,?,?)";

        try (Connection conexao = ConexaoBanco.obterConexao()) {
            PreparedStatement stm = conexao.prepareStatement(sql);

            String tipoPessoa = String.valueOf(pessoa.getTipoPessoa());

            stm.setString(1, tipoPessoa);
            stm.setString(2, pessoa.getNome());
            stm.setString(3, pessoa.getTelefone());
            stm.setString(4, pessoa.getEmail());
            if (pessoa instanceof PessoaFisica) {
                PessoaFisica pf = (PessoaFisica) pessoa;
                stm.setString(5, pf.getCpf());
                stm.setString(6, null);
            } else if (pessoa instanceof PessoaJuridica) {
                PessoaJuridica pj = (PessoaJuridica) pessoa;
                stm.setString(5, null);
                stm.setString(6, pj.getCnpj());
            }

            stm.execute();
            System.out.println("Cliente salvo com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
