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
        return String.format("ID: %d | Nome: %s | CPF: %s | E-mail: %s | Telefone %s | Endereço %s",
                getId(), getNome(), cnpj, getEmail(), getListaTelefones(), getEndereco());
    }
}
