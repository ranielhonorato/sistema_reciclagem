package entities;

public class TelefoneFuncionario {
    protected int idTelefone;
    protected String matricula;
    protected String numeroTelefone;

    public TelefoneFuncionario(String matricula, String numeroTelefone) {
        this.matricula = matricula;
        this.numeroTelefone = numeroTelefone;
    }

    public TelefoneFuncionario(int idTelefone, String matricula, String numeroTelefone) {
        this(matricula, numeroTelefone);
        this.idTelefone = idTelefone;
    }

    public int getIdTelefone() {
        return idTelefone;
    }

    public void setIdTelefone(int idTelefone) {
        this.idTelefone = idTelefone;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNumeroTelefone() {
        return numeroTelefone;
    }

    public void setNumeroTelefone(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }
}
