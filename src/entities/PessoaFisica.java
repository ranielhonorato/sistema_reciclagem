package entities;

public class PessoaFisica extends Pessoa{
    private int idPessoaFisica;
    private String cpf;

    public PessoaFisica() {
    }

    public PessoaFisica(String nome, String cpf, String telefone, String email, Endereco endereco) {
        super(nome, telefone, email, endereco);
        this.cpf = cpf;
    }

    public int getIdPessoaFisica() {
        return idPessoaFisica;
    }

    public String getCpf(){
        return cpf;
    }


}
