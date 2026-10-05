package entities;

public class PessoaFisica extends Pessoa {
    private String cpf;

    public PessoaFisica() {
    }

    // Construtor sem endereco para testes
    public PessoaFisica(String nome, String cpf, Telefone telefone, String email) {
        super(nome, telefone, email);
        this.cpf = cpf;
    }

    public PessoaFisica(String nome, String cpf, Telefone telefone, String email, Endereco endereco) {
        super(nome, telefone, email, endereco);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }


}
