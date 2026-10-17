package entities;

public class Funcionario {
    protected int idFuncionario;
    protected String nomeCompleto;
    protected String cpf;
    protected Double salario;
    protected String matricula;
    protected Endereco idEndereco;
    protected Cargo idCargo;
    protected Telefone idTelefone;

    public Funcionario(){}

    public Funcionario(int idFuncionario, String nomeCompleto, String cpf, Double salario, String matricula, Endereco idEndereco, Cargo idCargo, Telefone idTelefone) {
        this.idFuncionario = idFuncionario;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.salario = salario;
        this.matricula = matricula;
        this.idEndereco = idEndereco;
        this.idCargo = idCargo;
        this.idTelefone = idTelefone;
    }

    public int getIdFuncionario() {
        return this.idFuncionario;
    }

    public String getNomeCompleto() {
        return this.nomeCompleto;
    }

    public String getCpf() {
        return this.cpf;
    }

    public Double getSalario() {
        return this.salario;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public Endereco getIdEndereco() {
        return this.idEndereco;
    }

    public Cargo getIdCargo() {
        return this.idCargo;
    }

    public Telefone getIdTelefone() {
        return this.idTelefone;
    }
}
