package entities;

public class Cliente {
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private Endereco endereco;
<<<<<<< HEAD
    
=======

>>>>>>> 8371829626b177538399fe1c184f5ae520e4b9cb
    public Cliente() {
    }

    public Cliente(String nome, String cpf, String telefone, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

<<<<<<< HEAD
    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
=======
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
>>>>>>> 8371829626b177538399fe1c184f5ae520e4b9cb
        this.endereco = endereco;
    }

}
