package service;

import entities.MaterialSolicitado;
import entities.SolicitacaoRetirada;
import entities.Classificadores.StatusSolicitacaoRetirada;
import repository.SolicitacaoRetiradaRepository;

import java.time.LocalDate;
import java.util.List;

public class SolicitacaoRetiradaService {
    private final SolicitacaoRetiradaRepository repository;

    public SolicitacaoRetiradaService() {
        this(new SolicitacaoRetiradaRepository());
    }

    public SolicitacaoRetiradaService(SolicitacaoRetiradaRepository repository) {
        this.repository = repository;
    }

    public int abrir(SolicitacaoRetirada solicitacao) {
        if (solicitacao.getClienteId() <= 0) {
            throw new IllegalArgumentException("O ID do cliente deve ser positivo.");
        }
        if (solicitacao.getEnderecoRetirada() == null || solicitacao.getEnderecoRetirada().isBlank()) {
            throw new IllegalArgumentException("O endereço para retirada é obrigatório.");
        }
        if (solicitacao.getDataRetirada() == null
                || solicitacao.getDataRetirada().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data para retirada não pode ser anterior a hoje.");
        }
        if (solicitacao.getMateriais().isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos um material para retirada.");
        }

        for (MaterialSolicitado material : solicitacao.getMateriais()) {
            if (material.getTipo() == null || material.getTipo().isBlank()) {
                throw new IllegalArgumentException("O tipo de cada material é obrigatório.");
            }
            if (material.getPesoKg() == null || material.getPesoKg().signum() <= 0) {
                throw new IllegalArgumentException("A quantidade de cada material deve ser maior que zero.");
            }
        }

        return repository.salvar(solicitacao);
    }

    public List<SolicitacaoRetirada> listarPorCliente(int clienteId) {
        if (clienteId <= 0) {
            throw new IllegalArgumentException("O ID do cliente deve ser positivo.");
        }
        return repository.listarPorCliente(clienteId);
    }

    public List<SolicitacaoRetirada> listarAbertas() {
        return repository.listarAbertas();
    }

    public boolean atualizarStatus(int solicitacaoId, StatusSolicitacaoRetirada status) {
        if (solicitacaoId <= 0) {
            throw new IllegalArgumentException("O ID da solicitação deve ser positivo.");
        }
        if (status == null) {
            throw new IllegalArgumentException("O status da solicitação é obrigatório.");
        }
        return repository.atualizarStatus(solicitacaoId, status);
    }
}
