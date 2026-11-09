package entities;

import entities.Classificadores.StatusMaterial;

public class Material {
    private Integer idMaterial;
    private String tipo; // Ex: Plastico PET, Papelao, vidro, etc...
    private double pesoKg;
    private StatusMaterial status;

    public Material(String tipo, double pesoKg) {
        this.tipo = tipo;
        this.pesoKg = pesoKg;
        this.status = StatusMaterial.BRUTO_RECEBIDO;
    }

    public Integer getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(Integer idMaterial) {
        this.idMaterial = idMaterial;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public StatusMaterial getStatus() {
        return status;
    }

    public void setStatus(StatusMaterial status) {
        this.status = status;
    }
}