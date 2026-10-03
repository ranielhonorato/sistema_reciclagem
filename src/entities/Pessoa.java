package entities;

import enums.TipoPessoa;

public abstract class Pessoa {
    private int idPessoa;
    private TipoPessoa tipoPessoa;
    private String nome;
    private String telefone;
    private String email;
    private Endereco endereco;

    public Pessoa() {
    }

    // construtor sem endereco para testes
    public Pessoa(TipoPessoa tipoPessoa, String nome, String telefone, String email) {
        this.tipoPessoa = tipoPessoa;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public Pessoa(TipoPessoa tipoPessoa, String nome, String telefone, String email, Endereco endereco) {
        this.tipoPessoa = tipoPessoa;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    public TipoPessoa getTipoPessoa() {
        return tipoPessoa;
    }

    public void setTipoPessoa(TipoPessoa tipoPessoa) {
        this.tipoPessoa = tipoPessoa;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}