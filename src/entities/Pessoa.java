package entities;

public abstract class Pessoa {
    private int idPessoa;
    private String nome;
    private Telefone telefone;
    private String email;
    private Endereco endereco;

    public Pessoa() {
    }

    public Pessoa(String nome, Telefone telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public Pessoa(String nome, Telefone telefone, String email, Endereco endereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    public int getIdPessoa() {
        return idPessoa;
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

    @Override
    public String toString() {
        return "ID        : " + idPessoa + "\n" +
                "Nome      : " + nome + "\n" +
                "E-mail    : " + email + "\n" +
                telefone + "\n" +
                endereco;
    }
}