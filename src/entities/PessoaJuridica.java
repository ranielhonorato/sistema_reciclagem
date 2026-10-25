package entities;

public class PessoaJuridica extends Pessoa {
    private String cnpj;

    public PessoaJuridica() {
    }

    public PessoaJuridica(Integer id, String nome, String cnpj, Telefone telefone, String email, Endereco endereco){
        super(id,nome,telefone,email, endereco);
        this.cnpj = cnpj;
    }

    public PessoaJuridica(String nome, String cnpj, Telefone telefone, String email, Endereco endereco) {
        super(nome, telefone, email, endereco);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    @Override
    public String toString() {
        return "Pessoa Jurídica {\n" +
                "ID       : " + getIdPessoa() + "\n" +
                "Nome     : " + getNome() + "\n" +
                "CNPJ     : " + cnpj + "\n" +
                "E-mail   : " + getEmail() + "\n" +
                "Telefone : " + getTelefone() + "\n" +
                "Endereço : " + getEndereco() + "\n" +
                "}";
    }
}
