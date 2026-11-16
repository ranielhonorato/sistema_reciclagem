package entities;

import java.util.List;

public class PessoaJuridica extends Pessoa {
    private String cnpj;

    public PessoaJuridica() {
    }

    public PessoaJuridica(Integer id, String nome, String cnpj, List<Telefone> telefone, String email, Endereco endereco){
        super(id,nome,telefone,email, endereco);
        this.cnpj = cnpj;
    }

    public PessoaJuridica(String nome, String cnpj, List<Telefone> telefone, String email, Endereco endereco) {
        super(nome, telefone, email, endereco);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    @Override
    public String toString() {
        return "Pessoa Jurídica {\n" +
                "ID       : " + getId() + "\n" +
                "Nome     : " + getNome() + "\n" +
                "CNPJ     : " + cnpj + "\n" +
                "E-mail   : " + getEmail() + "\n" +
                "Telefone : " + getListaTelefones() + "\n" +
                "Endereço : " + getEndereco() + "\n" +
                "}";
    }
}
