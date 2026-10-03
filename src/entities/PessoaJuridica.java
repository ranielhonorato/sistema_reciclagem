package entities;

import enums.TipoPessoa;

public class PessoaJuridica extends Pessoa {
    private String cnpj;

    public PessoaJuridica() {
    }

    // construtor sem endereco para testes
    public PessoaJuridica(TipoPessoa tipoPessoa, String nome, String cnpj, String telefone, String email){
        super(tipoPessoa,nome,telefone,email);
        this.cnpj = cnpj;
    }

    public PessoaJuridica(TipoPessoa tipoPessoa, String nome, String cnpj, String telefone, String email, Endereco endereco) {
        super(tipoPessoa, nome, telefone, email, endereco);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }
}
