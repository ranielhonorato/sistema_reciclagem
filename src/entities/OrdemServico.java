package entities;

import entities.Classificadores.StatusOs;
import entities.Classificadores.TipoOs;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemServico {
    private Integer idOs;
    private LocalDate dataAbertura;
    private LocalDate dataConclusao;
    private TipoOs tipo; // coleta_cliente, recebimento_terceiro ou venda_material
    private StatusOs status;
    private Pessoa envolvido; // Pode ser o Cliente (coleta), o Terceiro ou o Comprador
    private List<Material> materiais;

    public OrdemServico(TipoOs tipo, Pessoa envolvido) {
        this.dataAbertura = LocalDate.now();
        this.tipo = tipo;
        this.status = StatusOs.ABERTA;
        this.envolvido = envolvido;
        this.materiais = new ArrayList<>();
    }

    public void adicionarMaterial(Material material) {
        this.materiais.add(material);
    }

    public Integer getIdOs() {
        return idOs;
    }

    public void setIdOs(int idOs) {
        this.idOs = idOs;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDate dataConclusao) {
        this.dataConclusao = dataConclusao;
    }

    public TipoOs getTipo() {
        return tipo;
    }

    public void setTipo(TipoOs tipo) {
        this.tipo = tipo;
    }

    public StatusOs getStatus() {
        return status;
    }

    public void setStatus(StatusOs status) {
        this.status = status;
    }

    public Pessoa getEnvolvido() {
        return envolvido;
    }

    public void setEnvolvido(Pessoa envolvido) {
        this.envolvido = envolvido;
    }

    public List<Material> getMateriais() {
        return materiais;
    }

    public void setMateriais(List<Material> materiais) {
        this.materiais = materiais;
    }
}