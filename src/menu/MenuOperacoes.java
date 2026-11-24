package menu;

import entities.Material;
import entities.OrdemServico;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import repository.EnderecoRepository;
import repository.PessoaFisicaRepository;
import repository.PessoaJuridicaRepository;
import repository.TelefoneRepository;
import service.OperacoesReciclagemService;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuOperacoes {

    

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        OperacoesReciclagemService operacoesService = new OperacoesReciclagemService();
        List<Material> estoquetemporarioList = new ArrayList<>();
        
        // Instanciando os serviços de clientes 
        TelefoneRepository telefoneRepo = new TelefoneRepository();
        EnderecoRepository enderecoRepo = new EnderecoRepository();
        PessoaFisicaService pfService = new PessoaFisicaService(new PessoaFisicaRepository(telefoneRepo, enderecoRepo));
        
        
        PessoaJuridicaService pjService = new PessoaJuridicaService(new PessoaJuridicaRepository(telefoneRepo, enderecoRepo));

        int escolhaMenu = -1;

        do {
            System.out.println("\n========== MENU OPERAÇÕES (OS) ==========");
            System.out.println("1 - Abrir OS de Coleta (Cliente)");
            System.out.println("2 - Receber Material de Terceiros");
            System.out.println("3 - Processar Triagem do Pátio");
            System.out.println("4 - Tratar Materiais (Lavar/Prensar)");
            System.out.println("5 - Gerar OS de Venda (Comprador)");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            
            try {
                escolhaMenu = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (escolhaMenu) {
                case 1:
                    System.out.println("\n--- Abrindo OS de Coleta ---");
                    System.out.print("Digite o ID do Cliente (Pessoa Física) que solicitou: ");
                    int idCliente = Integer.parseInt(sc.nextLine());
                    PessoaFisica cliente = pfService.buscarPorId(idCliente);

                    if (cliente != null && cliente.getNome() != null) {
                        OrdemServico novaOs = operacoesService.abrirOsColeta(cliente);
                        System.out.println("OS aberta com sucesso! Status atual: " + novaOs.getStatus());
                    } else {
                        System.out.println("Erro: Cliente não encontrado.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Recebendo Material de Terceiros ---");
                    System.out.print("Digite o ID do Terceiro (Pessoa Física) que está a entregar: ");
                    int idTerceiro = Integer.parseInt(sc.nextLine());
                    PessoaFisica terceiro = pfService.buscarPorId(idTerceiro);

                    if (terceiro != null && terceiro.getNome() != null) {
                        System.out.print("Qual é o tipo de material? (Ex: PET, Alumínio, Papelão): ");
                        String tipo = sc.nextLine();
                        System.out.print("Qual é o peso em KG? ");
                        double peso = Double.parseDouble(sc.nextLine());

                        List<Material> cargaEntrada = new ArrayList<>();
                        cargaEntrada.add(new Material(tipo, peso));

                        OrdemServico osTerceiro = operacoesService.receberMaterialTerceiros(terceiro, cargaEntrada);
                        
                        // Adicionamos a carga ao nosso estoque virtual da empresa
                        estoquetemporarioList.addAll(osTerceiro.getMateriais());
                        System.out.println("Material recebido e adicionado ao pátio da empresa!");
                    } else {
                        System.out.println("Erro: Terceiro não encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Processando Triagem ---");
                    if (estoquetemporarioList.isEmpty()) {
                        System.out.println("O pátio está vazio. Receba materiais primeiro (Opção 2).");
                    } else {
                        // O serviço vai varrer o estoque temporario e mudar quem é BRUTO para TRIADO
                        operacoesService.processarTriagem(estoquetemporarioList);
                    }
                    break;

                case 4:
                    System.out.println("\n--- Tratando Materiais ---");
                    if (estoquetemporarioList.isEmpty()) {
                        System.out.println("Não há materiais para tratar.");
                    } else {
                        // O serviço vai varrer o estoque e mudar quem é TRIADO para TRATADO
                        operacoesService.tratarMaterial(estoquetemporarioList);
                    }
                    break;

                case 5:
                    System.out.println("\n--- Gerando OS de Venda ---");
                    System.out.print("Digite o ID do Comprador (Pessoa Física para teste): ");
                    int idComprador = Integer.parseInt(sc.nextLine());
                    PessoaFisica comprador = pfService.buscarPorId(idComprador);

                    if (comprador != null && comprador.getNome() != null) {
                        
                        // Separar apenas os materiais que já foram tratados para poder vender
                        List<Material> cargaParaVenda = new ArrayList<>();
                        for (Material m : estoquetemporarioList) {
                            if (m.getStatus().name().equals("TRATADO")) {
                                cargaParaVenda.add(m);
                            }
                        }

                        if (cargaParaVenda.isEmpty()) {
                            System.out.println("Erro: Não há materiais TRATADOS no estoque prontos para venda.");
                        } else {
                            try {
                                OrdemServico osVenda = operacoesService.gerarOsVenda(comprador, cargaParaVenda);
                                
                                // Remove os materiais vendidos do estoque temporario
                                estoquetemporarioList.removeAll(cargaParaVenda);
                                System.out.println("Sucesso! OS de Venda Concluída.");
                            } catch (IllegalStateException e) {
                                System.out.println("Falha na venda: " + e.getMessage());
                            }
                        }
                    } else {
                        System.out.println("Erro: Comprador não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (escolhaMenu != 0);
    }
}