package entities;

import enums.TipoPessoa;

public class PessoaFisica extends Pessoa {
    private String cpf;

    public PessoaFisica() {
    }

    // Construtor sem endereco para testes
    public PessoaFisica(TipoPessoa tipoPessoa, String nome, String cpf, String telefone, String email) {
        super(tipoPessoa, nome, telefone, email);
        this.cpf = cpf;
    }

    public PessoaFisica(TipoPessoa tipoPessoa, String nome, String cpf, String telefone, String email, Endereco endereco) {
        super(tipoPessoa, nome, telefone, email, endereco);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }


}
