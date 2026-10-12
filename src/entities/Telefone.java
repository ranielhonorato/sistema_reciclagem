package entities;

public class Telefone {
    private int id;
    private String numero;

    public Telefone(){}

    public Telefone(String numero) {
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return  "ID     : " + id + "\n" +
                "Número : " + numero + "\n" +
                "}";
    }
}
