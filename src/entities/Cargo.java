package entities;

public class Cargo {
    protected Integer idCargo;
    protected String nomeCargo;
    protected Double valorSalario;
    protected String descricao;

    public Cargo() {}

    public Cargo(String nomeCargo, Double valorSalario, String descricao) {
        this.nomeCargo = nomeCargo;
        this.valorSalario = valorSalario;
        this.descricao = descricao;
    }

    public Cargo(Integer idCargo, String nomeCargo, Double valorSalario, String descricao) {
        this(nomeCargo, valorSalario, descricao);
        this.idCargo = idCargo;
    }

    public Integer getIdCargo() { return idCargo; }
    public void setIdCargo(Integer idCargo) { this.idCargo = idCargo; }

    public String getNomeCargo() { return nomeCargo; }
    public void setNomeCargo(String nomeCargo) { this.nomeCargo = nomeCargo; }

    public Double getValorSalario() { return valorSalario; }
    public void setValorSalario(Double valorSalario) { this.valorSalario = valorSalario; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}