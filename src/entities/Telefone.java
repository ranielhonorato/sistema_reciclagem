package entities;

public class Telefone {
    private Integer idTelefone;
    private String numero;

    public Telefone(){}

    public Telefone(String numero) {
        this.numero = numero;
    }

    public Integer getId(){
        return idTelefone;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return  String.format("Numero:  %s", numero);
    }
}
