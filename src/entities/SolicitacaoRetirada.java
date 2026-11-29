package entities;

import entities.Classificadores.StatusSolicitacaoRetirada;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SolicitacaoRetirada {
    private Integer id;
    private final int clienteId;
    private final String enderecoRetirada;
    private final LocalDate dataRetirada;
    private final LocalDate dataAbertura;
    private StatusSolicitacaoRetirada status;
    private final List<MaterialSolicitado> materiais;

    public SolicitacaoRetirada(int clienteId, String enderecoRetirada, LocalDate dataRetirada) {
        this.clienteId = clienteId;
        this.enderecoRetirada = enderecoRetirada;
        this.dataRetirada = dataRetirada;
        this.dataAbertura = LocalDate.now();
        this.status = StatusSolicitacaoRetirada.ABERTA;
        this.materiais = new ArrayList<>();
    }

    public SolicitacaoRetirada(int id, int clienteId, String enderecoRetirada, LocalDate dataRetirada,
            LocalDate dataAbertura, StatusSolicitacaoRetirada status) {
        this.id = id;
        this.clienteId = clienteId;
        this.enderecoRetirada = enderecoRetirada;
        this.dataRetirada = dataRetirada;
        this.dataAbertura = dataAbertura;
        this.status = status;
        this.materiais = new ArrayList<>();
    }

    public void adicionarMaterial(MaterialSolicitado material) {
        materiais.add(material);
    }

    public Integer getId() {
        return id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public String getEnderecoRetirada() {
        return enderecoRetirada;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public StatusSolicitacaoRetirada getStatus() {
        return status;
    }

    public void setStatus(StatusSolicitacaoRetirada status) {
        this.status = status;
    }

    public List<MaterialSolicitado> getMateriais() {
        return materiais;
    }

    public void setId(int id) {
        this.id = id;
    }
}
