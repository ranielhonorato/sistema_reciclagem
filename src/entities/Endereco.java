package entities;

public class Endereco {
    private Integer idEndereco;
    private String rua;
    private String bairro;
    private String cep;

    public Endereco() {
    }

    public Endereco(String rua, String bairro, String cep) {
        this.rua = rua;
        this.bairro = bairro;
        this.cep = cep;
    }

    public Endereco(int idEndereco, String rua, String bairro, String cep) {
        this(rua, bairro, cep);
        this.idEndereco = idEndereco;
    }

    public int getIdEndereco() {
        return idEndereco;
    }

    public void setIdEndereco(int idEndereco) {
        this.idEndereco = idEndereco;
    }

    public Integer getId(){
        return idEndereco;
    }


    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    @Override
    public String toString() {
        return String.format("rua: %s | bairro: %s | cep: %s",
                rua, bairro, cep);
    }

    
}
