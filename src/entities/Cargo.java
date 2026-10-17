package entities;

public class Cargo {
    private int idCargo;
    private String nomeCargo;
    private Double valorSalario;
    private String descricao;

    public Cargo() {}

    public Cargo(int idCargo, String nomeCargo, Double valorSalario, String descricao) {
        this.idCargo = idCargo;
        this.nomeCargo = nomeCargo;
        this.valorSalario = valorSalario;
        this.descricao = descricao;
    }

    public int getIdCargo() { return idCargo; }
    public void setIdCargo(int idCargo) { this.idCargo = idCargo; }
    
    public String getNomeCargo() { return nomeCargo; }
    public void setNomeCargo(String nomeCargo) { this.nomeCargo = nomeCargo; }
    
    public Double getValorSalario() { return valorSalario; }
    public void setValorSalario(Double valorSalario) { this.valorSalario = valorSalario; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}