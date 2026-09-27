package entities;

public class PessoaJuridica extends Pessoa {
    private  int idPessoaJuridica;
    private String cnpj;

    public PessoaJuridica(){}

    public PessoaJuridica(String nome, String cnpj, String telefone, String email, Endereco endereco){
        super(nome, telefone, email, endereco);
        this.cnpj = cnpj;
    }

    public int getIdPessoaJuridica() {
        return idPessoaJuridica;
    }

    public String getCnpj() {
        return cnpj;
    }
}
