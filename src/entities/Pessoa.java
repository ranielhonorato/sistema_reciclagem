package entities;

import java.util.List;

public abstract class Pessoa {
    private  Integer id;
    private String nome;
    private Telefone telefone;
    private String email;
    private Endereco endereco;
    private List<Telefone> listaTelefone;

    public Pessoa(){}

    public Pessoa(String nome, Telefone telefone, String email, Endereco endereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    public Pessoa(Integer id, String nome, Telefone telefone, String email, Endereco endereco) {
        this.id = id;
        this(nome,telefone, email, endereco);
    }

    public Pessoa(Integer id, String nome, List<Telefone> listaTelefones, String email, Endereco endereco){
        this.listaTelefone = listaTelefones;
        this.id = id;
        this.nome = nome; 
        this.email = email;
        this.endereco = endereco;
    }

    public Integer getIdPessoa() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Telefone getTelefone() {
        return telefone;
    }

    public void setTelefone(Telefone telefone) {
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

    public void AdicionarTelefoneLista(Telefone telefone){
        listaTelefone.add(telefone);
    }

    public List<Telefone> getListaTelefones(){
        return listaTelefone;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | E-mail: %s | Tel: %s",
                id, nome, email, telefone);
    }
}