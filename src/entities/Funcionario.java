package entities;

public class Funcionario {
    protected int idFuncionario;
    protected String nomeCompleto;
    protected String cpf;
    protected String matricula;
    protected EnderecoFuncionario enderecoFuncionario;
    protected Cargo cargo;

    public Funcionario(){}

    public Funcionario(
        String nomeCompleto, 
        String cpf, 
        String matricula, 
        EnderecoFuncionario enderecoFuncionario, 
        Cargo cargo) {

        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.matricula = matricula;
        this.enderecoFuncionario = enderecoFuncionario;
        this.cargo = cargo;
    }

    public Funcionario(
        int idFuncionario,
        String nomeCompleto,
        String cpf,
        String matricula,
        EnderecoFuncionario enderecoFuncionario,
        Cargo cargo) {
        this(nomeCompleto, cpf, matricula, enderecoFuncionario , cargo);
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
        return this.idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNomeCompleto() {
        return this.nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }


    public String getMatricula() {
        return this.matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Cargo getCargo() {
        return this.cargo;
    }

    public EnderecoFuncionario getEnderecoFuncionario() {
        return this.enderecoFuncionario;
    }

    public int getIdEndereco() {
        return this.enderecoFuncionario.getIdEndereco();
    }

    public void setIdEndereco(int idEndereco) {
        this.enderecoFuncionario.setIdEndereco(idEndereco);
    }

    public int getIdCargo() {
        return this.cargo.getIdCargo();
    }

    public void setIdCargo(int idCargo) {
        this.cargo.setIdCargo(idCargo);
    }
}