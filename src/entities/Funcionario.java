package entities;

public class Funcionario {
    protected int idFuncionario;
    protected String nomeCompleto;
    protected String cpf;
    protected String matricula;
    protected int idEndereco;
    protected int idCargo;

    public Funcionario(){}

    public Funcionario(
        String nomeCompleto, 
        String cpf, 
        String matricula, 
        int idEndereco, 
        int idCargo) {

        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.matricula = matricula;
        this.idEndereco = idEndereco;
        this.idCargo = idCargo;
    }

    public Funcionario(
        int idFuncionario,
        String nomeCompleto,
        String cpf,
        String matricula,
        int idEndereco,
        int idCargo) {
        this(nomeCompleto, cpf, matricula, idEndereco , idCargo);
        this.idFuncionario = idFuncionario;
    }

    public Funcionario(
        String nomeCompleto,
        String cpf,
        String matricula)
        {
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.matricula = matricula;
        }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }


    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getIdEndereco() {
        return idEndereco;
    }

    public void setIdEndereco(int idEndereco) {
        this.idEndereco = idEndereco;
    }

    public int getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(int idCargo) {
        this.idCargo = idCargo;
    }
}