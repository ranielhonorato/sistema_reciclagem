package service;

import entities.Material;
import entities.OrdemServico;
import entities.Pessoa;
import entities.Classificadores.StatusMaterial;
import entities.Classificadores.StatusOs;
import entities.Classificadores.TipoOs;

import java.time.LocalDate;
import java.util.List;

public class OperacoesReciclagemService {

    // 1. Abertura de OS para coletas (Apenas cria o registo)
    public OrdemServico abrirOsColeta(Pessoa cliente) {
        System.out.println("A abrir OS de coleta para o cliente: " + cliente.getNome());
        return new OrdemServico(TipoOs.COLETA_CLIENTE, cliente);
    }

    // 2. Realização da coleta de materiais (Atualiza a OS e insere a carga)
    public void efetuarColeta(OrdemServico os, List<Material> materiaisRecolhidos) {
        if (os.getStatus() != StatusOs.ABERTA) {
            throw new IllegalStateException("A OS precisa estar ABERTA para efetuar a coleta.");
        }
        
        for (Material m : materiaisRecolhidos) {
            m.setStatus(StatusMaterial.BRUTO_RECEBIDO);
            os.adicionarMaterial(m);
        }
        
        os.setStatus(StatusOs.CONCLUIDA);
        os.setDataConclusao(LocalDate.now());
        System.out.println("Coleta concluída. Total de itens recolhidos: " + materiaisRecolhidos.size());
    }

    // 3. Recebimento de material externo por terceiros.
    public OrdemServico receberMaterialTerceiros(Pessoa terceiro, List<Material> materiaisEntregues) {
        OrdemServico os = new OrdemServico(TipoOs.RECEBIMENTO_TERCEIRO, terceiro);
        
        for (Material m : materiaisEntregues) {
            m.setStatus(StatusMaterial.BRUTO_RECEBIDO);
            os.adicionarMaterial(m);
        }
        
        os.setStatus(StatusOs.CONCLUIDA);
        os.setDataConclusao(LocalDate.now());
        System.out.println("Recebimento de terceiros concluído com sucesso.");
        return os;
    }

    // 4. Triagem do material coletado
    public void processarTriagem(List<Material> estoqueBruto) {
        int contagem = 0;
        for (Material m : estoqueBruto) {
            if (m.getStatus() == StatusMaterial.BRUTO_RECEBIDO) {
                m.setStatus(StatusMaterial.TRIADO);
                contagem++;
            }
        }
        System.out.println(contagem + " lotes de materiais passaram pela triagem.");
    }

    // 5. Tratamento de materiais 
    public void tratarMaterial(List<Material> estoqueTriado) {
        int contagem = 0;
        for (Material m : estoqueTriado) {
            if (m.getStatus() == StatusMaterial.TRIADO) {
                m.setStatus(StatusMaterial.TRATADO);
                contagem++;
            }
        }
        System.out.println(contagem + " lotes de materiais foram tratados e estão prontos para venda.");
    }

    // 6. Envio do material para venda
    public OrdemServico gerarOsVenda(Pessoa comprador, List<Material> estoquePronto) {
        OrdemServico osVenda = new OrdemServico(TipoOs.VENDA_MATERIAL, comprador);
        
        for (Material m : estoquePronto) {
            if (m.getStatus() != StatusMaterial.TRATADO) {
                throw new IllegalStateException("Apenas materiais TRATADOS podem ser vendidos.");
            }
            m.setStatus(StatusMaterial.VENDIDO);
            osVenda.adicionarMaterial(m);
        }
        
        osVenda.setStatus(StatusOs.CONCLUIDA);
        osVenda.setDataConclusao(LocalDate.now());
        System.out.println("Venda concluída para " + comprador.getNome() + ". Carga: " + estoquePronto.size() + " itens.");
        return osVenda;
    }
}