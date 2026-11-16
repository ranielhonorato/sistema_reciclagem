package entities;

import java.util.ArrayList;
import java.util.List;

public abstract class Pessoa {
    private Integer id;
    private String nome;
    private String email;
    private Endereco endereco;

    private List<Telefone> listaTelefone = new ArrayList<>();

    public Pessoa() {
    }

    public Pessoa(String nome, List<Telefone> listaTelefone, String email, Endereco endereco) {
        this.nome = nome;
        this.listaTelefone = listaTelefone;
        this.email = email;
        this.endereco = endereco;
    }

    public Pessoa(Integer id, String nome, List<Telefone> listaTelefone, String email, Endereco endereco) {
        this(nome, listaTelefone, email, endereco);
        this.id = id;
    }


    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Telefone> adicionarTelefone(Telefone telefone) {
        if (telefone != null) {
            this.listaTelefone.add(telefone);
        }
        return this.listaTelefone;
    }

    public List<Telefone> getListaTelefones() {
        return listaTelefone;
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

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | E-mail: %s | Tel: %s", id, nome, email, listaTelefone);
    }
}