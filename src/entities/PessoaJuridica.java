package entities;

public class PessoaJuridica extends Pessoa {
    private String cnpj;

    public PessoaJuridica() {
    }

    // construtor sem endereco para testes
    public PessoaJuridica(String nome, String cnpj, Telefone telefone, String email){
        super(nome,telefone,email);
        this.cnpj = cnpj;
    }

    public PessoaJuridica(String nome, String cnpj, Telefone telefone, String email, Endereco endereco) {
        super(nome, telefone, email, endereco);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }
}
