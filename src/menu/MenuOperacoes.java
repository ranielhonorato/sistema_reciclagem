package menu;

import entities.Classificadores.StatusSolicitacaoRetirada;
import entities.Material;
import entities.MaterialSolicitado;
import entities.OrdemServico;
import entities.PessoaFisica;
import entities.SolicitacaoRetirada;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import repository.EnderecoRepository;
import repository.PessoaFisicaRepository;
import repository.PessoaJuridicaRepository;
import repository.TelefoneRepository;
import service.OperacoesReciclagemService;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;
import service.SolicitacaoRetiradaService;
import static util.Modificar.limparConsole;
import static util.Modificar.pausar;

public class MenuOperacoes {

    private static int converterOpcao(String opcao) {
        if (opcao.equals("0") || opcao.equalsIgnoreCase("voltar")
                || opcao.equalsIgnoreCase("sair")) return 0;
        if (opcao.equals("1") || opcao.toLowerCase().contains("abrir")) return 1;
        if (opcao.equals("2") || opcao.equalsIgnoreCase("receber")
                || opcao.toLowerCase().contains("terceiros")) return 2;
        if (opcao.equals("3") || opcao.toLowerCase().contains("triagem")) return 3;
        if (opcao.equals("4") || opcao.toLowerCase().contains("tratar")) return 4;
        if (opcao.equals("5") || opcao.toLowerCase().contains("venda")) return 5;
        if (opcao.equals("6") || opcao.toLowerCase().contains("listar solicitacoes")
                || opcao.toLowerCase().contains("listar solicitações")) return 6;
        if (opcao.equals("7") || opcao.toLowerCase().contains("atualizar status")) return 7;
        try {
            return Integer.parseInt(opcao);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        OperacoesReciclagemService operacoesService = new OperacoesReciclagemService();
        SolicitacaoRetiradaService solicitacaoService = new SolicitacaoRetiradaService();
        List<Material> estoquetemporarioList = new ArrayList<>();
        
        TelefoneRepository telefoneRepo = new TelefoneRepository();
        EnderecoRepository enderecoRepo = new EnderecoRepository();
        PessoaFisicaService pfService = new PessoaFisicaService(new PessoaFisicaRepository(telefoneRepo, enderecoRepo));
        
        
        PessoaJuridicaService pjService = new PessoaJuridicaService(new PessoaJuridicaRepository(telefoneRepo, enderecoRepo));

        int escolhaMenu = -1;

        do {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("               Menu de Operações");
            System.out.println("==================================================");
            System.out.println("[1] - Abrir OS de Coleta (Cliente)");
            System.out.println("[2] - Receber Material de Terceiros");
            System.out.println("[3] - Processar Triagem do Pátio");
            System.out.println("[4] - Tratar Materiais (Lavar/Prensar)");
            System.out.println("[5] - Gerar OS de Venda (Comprador)");
            System.out.println("[6] - Listar solicitações de retirada abertas");
            System.out.println("[7] - Atualizar status de solicitação de retirada");
            System.out.println("[0] - Voltar");
            System.out.println("==================================================");
            System.out.print("Informe o número ou nome da opção: ");
            
            try {
                escolhaMenu = converterOpcao(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Tente novamente.");
                pausar(3);
                continue;
            }

            switch (escolhaMenu) {
                case 1:
                    System.out.println("\n--- Abrindo OS de Coleta ---");
                    System.out.print("Digite o ID do Cliente (Pessoa Física) que solicitou: ");
                    Integer idClienteEntrada = lerInteiro(sc, "ID inválido.");
                    if (idClienteEntrada == null) break;
                    int idCliente = idClienteEntrada;
                    PessoaFisica cliente = pfService.buscarPorId(idCliente);

                    if (cliente != null && cliente.getNome() != null) {
                        OrdemServico novaOs = operacoesService.abrirOsColeta(cliente);
                        System.out.println("OS aberta com sucesso! Status atual: " + novaOs.getStatus());
                    } else {
                        System.out.println("Erro: Cliente não encontrado.");
                        pausar(3);
                    }
                    break;

                case 2:
                    System.out.println("\n--- Recebendo Material de Terceiros ---");
                    System.out.print("Digite o ID do Terceiro (Pessoa Física) que está a entregar: ");
                    Integer idTerceiroEntrada = lerInteiro(sc, "ID inválido.");
                    if (idTerceiroEntrada == null) break;
                    int idTerceiro = idTerceiroEntrada;
                    PessoaFisica terceiro = pfService.buscarPorId(idTerceiro);

                    if (terceiro != null && terceiro.getNome() != null) {
                        System.out.print("Qual é o tipo de material? (Ex: PET, Alumínio, Papelão): ");
                        String tipo = sc.nextLine();
                        System.out.print("Qual é o peso em KG? ");
                        Double pesoEntrada = lerDouble(sc, "Peso inválido. Digite um número.");
                        if (pesoEntrada == null) break;
                        double peso = pesoEntrada;

                        List<Material> cargaEntrada = new ArrayList<>();
                        cargaEntrada.add(new Material(tipo, peso));

                        OrdemServico osTerceiro = operacoesService.receberMaterialTerceiros(terceiro, cargaEntrada);
                        
                        // Adicionamos a carga ao nosso estoque virtual da empresa
                        estoquetemporarioList.addAll(osTerceiro.getMateriais());
                        System.out.println("Material recebido e adicionado ao pátio da empresa!");
                    } else {
                        System.out.println("Erro: Terceiro não encontrado.");
                        pausar(3);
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
                    Integer idCompradorEntrada = lerInteiro(sc, "ID inválido.");
                    if (idCompradorEntrada == null) break;
                    int idComprador = idCompradorEntrada;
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
                            pausar(3);
                        } else {
                            try {
                                OrdemServico osVenda = operacoesService.gerarOsVenda(comprador, cargaParaVenda);
                                
                                // Remove os materiais vendidos do estoque temporario
                                estoquetemporarioList.removeAll(cargaParaVenda);
                                System.out.println("Sucesso! OS de Venda Concluída.");
                            } catch (IllegalStateException e) {
                                System.out.println("Falha na venda: " + e.getMessage());
                                pausar(3);
                            }
                        }
                    } else {
                        System.out.println("Erro: Comprador não encontrado.");
                        pausar(3);
                    }
                    break;

                case 6:
                    listarSolicitacoesAbertas(solicitacaoService);
                    break;

                case 7:
                    System.out.print("ID da solicitação: ");
                    int solicitacaoId;
                    try {
                        solicitacaoId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException erro) {
                        System.out.println("ID inválido.");
                        pausar(3);
                        break;
                    }

                    StatusSolicitacaoRetirada[] statusDisponiveis = StatusSolicitacaoRetirada.values();
                    System.out.println("Novo status:");
                    for (int i = 1; i < statusDisponiveis.length; i++) {
                        System.out.println(i + " - " + statusDisponiveis[i]);
                    }

                    int opcaoStatus;
                    try {
                        opcaoStatus = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException erro) {
                        System.out.println("Opção de status inválida.");
                        pausar(3);
                        break;
                    }

                    if (opcaoStatus < 1 || opcaoStatus >= statusDisponiveis.length) {
                        System.out.println("Opção de status inválida.");
                        pausar(3);
                        break;
                    }

                    try {
                        boolean atualizada = solicitacaoService.atualizarStatus(
                                solicitacaoId, statusDisponiveis[opcaoStatus]);
                        if (atualizada) {
                            System.out.println("Status atualizado para "
                                    + statusDisponiveis[opcaoStatus] + ".");
                        } else {
                            System.out.println("Solicitação não encontrada.");
                            pausar(3);
                        }
                    } catch (IllegalArgumentException | IllegalStateException erro) {
                        System.out.println("Não foi possível atualizar o status: " + erro.getMessage());
                        pausar(3);
                    }
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    pausar(3);
            }

        } while (escolhaMenu != 0);
    }

    public static void menuConsultas() {
        Scanner scanner = new Scanner(System.in);
        SolicitacaoRetiradaService solicitacaoService = new SolicitacaoRetiradaService();

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("            Consultas de Operações");
            System.out.println("==================================================");
            System.out.println("[1] - Listar solicitações de retirada abertas");
            System.out.println("[0] - Voltar");
            System.out.println("==================================================");
            System.out.print("Informe o número ou nome da opção: ");

            String opcao = scanner.nextLine().trim();
            if (opcao.equals("0") || opcao.equalsIgnoreCase("voltar")
                    || opcao.equalsIgnoreCase("sair")) {
                return;
            }
            if (opcao.equals("1") || opcao.toLowerCase().contains("listar")) {
                listarSolicitacoesAbertas(solicitacaoService);
            } else {
                System.out.println("Opção inválida. Tente novamente.");
                pausar(3);
            }
        }
    }

    private static void listarSolicitacoesAbertas(
            SolicitacaoRetiradaService solicitacaoService) {
        try {
            List<SolicitacaoRetirada> solicitacoes = solicitacaoService.listarAbertas();
            if (solicitacoes.isEmpty()) {
                System.out.println("Não há solicitações de retirada abertas.");
            } else {
                for (SolicitacaoRetirada solicitacao : solicitacoes) {
                    System.out.println("\nSolicitação #" + solicitacao.getId()
                            + " | Cliente: " + solicitacao.getClienteId()
                            + " | Status: " + solicitacao.getStatus());
                    System.out.println("Abertura: " + solicitacao.getDataAbertura()
                            + " | Retirada desejada: " + solicitacao.getDataRetirada());
                    System.out.println("Endereço: " + solicitacao.getEnderecoRetirada());
                    for (MaterialSolicitado material : solicitacao.getMateriais()) {
                        System.out.println("- " + material.getTipo()
                                + ": " + material.getPesoKg() + " kg");
                    }
                }
            }
        } catch (IllegalStateException erro) {
            System.out.println("Não foi possível listar as solicitações: " + erro.getMessage());
            pausar(3);
        }
    }

    private static Integer lerInteiro(Scanner scanner, String mensagemErro) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException erro) {
            System.out.println(mensagemErro);
            pausar(3);
            return null;
        }
    }

    private static Double lerDouble(Scanner scanner, String mensagemErro) {
        try {
            return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException erro) {
            System.out.println(mensagemErro);
            pausar(3);
            return null;
        }
    }
}