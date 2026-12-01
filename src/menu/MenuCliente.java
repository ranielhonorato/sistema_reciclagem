package menu;

import entities.Endereco;
import entities.MaterialSolicitado;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import entities.SolicitacaoRetirada;
import entities.Telefone;
import entities.Classificadores.StatusSolicitacaoRetirada;
import repository.EnderecoRepository;
import repository.PessoaFisicaRepository;
import repository.PessoaJuridicaRepository;
import repository.TelefoneRepository;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;
import service.SolicitacaoRetiradaService;
import util.ValidadorDadosUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import static util.LeitorDadosUtil.sc;
import static util.Modificar.limparConsole;
import static util.Modificar.pausar;

public class MenuCliente {
    public static Integer executar() {
        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("                 Menu de Clientes");
            System.out.println("==================================================");
            System.out.println("[1] - Cadastrar cliente pessoa física");
            System.out.println("[2] - Cadastrar cliente pessoa jurídica");
            System.out.println("[3] - Buscar cliente por ID");
            System.out.println("[4] - Listar todos os clientes");
            System.out.println("[5] - Deletar cliente");
            System.out.println("[6] - Solicitar retirada de material");
            System.out.println("[7] - Consultar solicitações e status");
            System.out.println("[0] - Voltar");
            System.out.println("==================================================");
            System.out.print("Informe o número ou nome da opção: ");

            String opcao = sc.nextLine().trim();
            if (opcao.equals("0") || opcao.equalsIgnoreCase("voltar")
                    || opcao.equalsIgnoreCase("sair")) {
                return 0;
            }

            Integer resultado = executarAcao(converterOpcaoCliente(opcao));
            if (resultado == null) {
                System.out.println("Opção inválida. Tente novamente.");
                pausar(3);
            }
        }
    }

    private static Integer converterOpcaoCliente(String opcao) {
        if (opcao.equalsIgnoreCase("cadastrar pessoa fisica")
                || opcao.equalsIgnoreCase("cadastrar pessoa física")
                || opcao.equalsIgnoreCase("fisica")
                || opcao.equalsIgnoreCase("física"))
            return 1;
        if (opcao.equalsIgnoreCase("cadastrar pessoa juridica")
                || opcao.equalsIgnoreCase("cadastrar pessoa jurídica")
                || opcao.equalsIgnoreCase("juridica")
                || opcao.equalsIgnoreCase("jurídica"))
            return 2;
        if (opcao.equalsIgnoreCase("buscar") || opcao.equalsIgnoreCase("buscar cliente"))
            return 3;
        if (opcao.equalsIgnoreCase("listar") || opcao.equalsIgnoreCase("listar clientes"))
            return 4;
        if (opcao.equalsIgnoreCase("deletar") || opcao.equalsIgnoreCase("excluir"))
            return 5;
        if (opcao.equalsIgnoreCase("solicitar retirada")
                || opcao.equalsIgnoreCase("retirada"))
            return 6;
        if (opcao.equalsIgnoreCase("consultar") || opcao.equalsIgnoreCase("consultar solicitacoes")
                || opcao.equalsIgnoreCase("consultar solicitações"))
            return 7;
        try {
            return Integer.parseInt(opcao);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Integer executarAcao(Integer escolhaMenu) {
        if (escolhaMenu == null || escolhaMenu < 1 || escolhaMenu > 7) {
            return null;
        }
        TelefoneRepository telefoneRepository = new TelefoneRepository();
        EnderecoRepository enderecoRepository = new EnderecoRepository();
        PessoaFisicaRepository pessoaFisicaRepository = new PessoaFisicaRepository(telefoneRepository,
                enderecoRepository);
        PessoaJuridicaRepository pessoaJuridicaRepository = new PessoaJuridicaRepository(telefoneRepository,
                enderecoRepository);
        PessoaFisicaService pessoaFisicaService = new PessoaFisicaService(pessoaFisicaRepository);
        PessoaJuridicaService pessoaJuridicaService = new PessoaJuridicaService(pessoaJuridicaRepository);
        SolicitacaoRetiradaService solicitacaoService = new SolicitacaoRetiradaService();
        ValidadorDadosUtil validadorDadosUtil = new ValidadorDadosUtil();

        Endereco endereco = null;
        String cpf = null;
        String cnpj = null;
        LocalDate dataNascimento = null;

        if (escolhaMenu == 1 || escolhaMenu == 2) {
            limparConsole();
            System.out.println("\n========== INICIANDO CADASTRO DO CLIENTE ==========");
            String nome;
            while (true) {
                System.out.println("Digite o seu nome (ou sair): ");
                nome = sc.nextLine();
                if (nome.trim().equalsIgnoreCase("sair"))
                    return 0;
                try {
                    validadorDadosUtil.validarNome(nome);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    pausar(3);
                }
            }

            List<Telefone> telefones = new ArrayList<>();
            while (true) {
                String numeroTelefone;
                while (true) {
                    System.out.println("Digite o telefone do cliente (ou sair): ");
                    numeroTelefone = sc.nextLine();
                    if (numeroTelefone.trim().equalsIgnoreCase("sair"))
                        return 0;
                    try {
                        validadorDadosUtil.validarTelefone(numeroTelefone);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        pausar(3);
                    }
                }
                telefones.add(new Telefone(numeroTelefone));

                boolean cadastrarOutroTelefone;
                System.out.println("Digite 1 para cadastrar outro telefone ou 2 para continuar (ou sair): ");
                while (true) {
                    String opcaoTelefone = sc.nextLine();
                    if (opcaoTelefone.trim().equalsIgnoreCase("sair"))
                        return 0;
                    if (opcaoTelefone.equals("1")) {
                        cadastrarOutroTelefone = true;
                        break;
                    }
                    if (opcaoTelefone.equals("2")) {
                        cadastrarOutroTelefone = false;
                        break;
                    }
                    System.out.println("Opção inválida! Digite 1 ou 2.");
                    pausar(3);
                    System.out.println("Digite 1 para cadastrar outro telefone ou 2 para continuar (ou sair): ");
                }
                if (!cadastrarOutroTelefone)
                    break;
            }

            String email;
            while (true) {
                System.out.println("Digite o seu e-mail (ou sair): ");
                email = sc.nextLine();
                if (email.trim().equalsIgnoreCase("sair"))
                    return 0;
                try {
                    validadorDadosUtil.validarEmail(email);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    pausar(3);
                }
            }

            if (escolhaMenu == 1) {
                limparConsole();
                while (true) {
                    System.out.println("Digite a data de nascimento [dd/MM/yyyy] (ou sair): ");
                    String data = sc.nextLine();
                    if (data.trim().equalsIgnoreCase("sair"))
                        return 0;
                    try {
                        dataNascimento = validadorDadosUtil.validarData(data);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                while (true) {
                    System.out.println("Digite apenas os números do CPF (ou sair): ");
                    cpf = sc.nextLine();
                    if (cpf.trim().equalsIgnoreCase("sair"))
                        return 0;
                    try {
                        validadorDadosUtil.validarCpf(cpf);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        pausar(3);
                    }
                }
            } else {
                while (true) {
                    System.out.println("Digite apenas os números do CNPJ (ou sair): ");
                    cnpj = sc.nextLine();
                    if (cnpj.trim().equalsIgnoreCase("sair"))
                        return 0;
                    try {
                        validadorDadosUtil.validarCnpj(cnpj);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }

            System.out.println("\n========== CADASTRO ENDEREÇO DO CLIENTE ==========");
            String nomeRua;
            while (true) {
                System.out.println("Nome da rua (ou sair): ");
                nomeRua = sc.nextLine();
                if (nomeRua.trim().equalsIgnoreCase("sair"))
                    return 0;
                try {
                    ValidadorDadosUtil.validarLogradouro(nomeRua);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
            String nomeBairro;
            while (true) {
                System.out.println("Nome do bairro (ou sair): ");
                nomeBairro = sc.nextLine();
                if (nomeBairro.trim().equalsIgnoreCase("sair"))
                    return 0;
                try {
                    ValidadorDadosUtil.validarBairro(nomeBairro);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
            String numeroCep;
            while (true) {
                System.out.println("Número do CEP (ou sair): ");
                numeroCep = sc.nextLine();
                if (numeroCep.trim().equalsIgnoreCase("sair"))
                    return 0;
                try {
                    ValidadorDadosUtil.validarCep(numeroCep);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
            endereco = new Endereco(nomeRua, nomeBairro, numeroCep);

            if (escolhaMenu == 1) {
                limparConsole();
                PessoaFisica pessoaFisica = new PessoaFisica();
                pessoaFisica = new PessoaFisica(nome, dataNascimento, cpf, telefones, email, endereco);
                pessoaFisicaService.salvar(pessoaFisica);
            } else {
                PessoaJuridica pessoaJuridica = new PessoaJuridica();
                pessoaJuridica = new PessoaJuridica(nome, cnpj, telefones, email, endereco);
                pessoaJuridicaService.salvarPessoaJuridica(pessoaJuridica);
            }
            pausar(5);
        }

        if (escolhaMenu == 3) {
            limparConsole();
            System.out.println("Digite o ID do cliente que esta procurando (ou sair): ");
            String entradaId = sc.nextLine();
            if (entradaId.trim().equalsIgnoreCase("sair"))
                return 0;
            Integer idProcurado;
            try {
                idProcurado = Integer.parseInt(entradaId);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido!");
                return escolhaMenu;
            }

            PessoaFisica pf = pessoaFisicaService.buscarPorId(idProcurado);
            PessoaJuridica pj = pessoaJuridicaService.buscarPorId(idProcurado);

            if (pf != null) {
                System.out.println(pf);
            } else if (pj != null) {
                System.out.println(pj);
            } else {
                System.out.println("Cliente com ID " + idProcurado + " não encontrado!");
            }
            pausar(5);
        }

        if (escolhaMenu == 4) {
            limparConsole();
            if (!pessoaFisicaService.listar().isEmpty() || !pessoaJuridicaRepository.listar().isEmpty()) {
                System.out.println("Clientes: ");
                pessoaFisicaService.listar().forEach(System.out::println);
                pessoaJuridicaService.listar().forEach(System.out::println);
            } else {
                System.out.println("Não existem clientes cadastrados no banco de dados.");
            }
            pausar(5);
        }

        if (escolhaMenu == 5) {
            limparConsole();
            System.out.println("Digite o ID do cliente que deseja deletar (ou sair): ");
            String entradaId = sc.nextLine();
            if (entradaId.trim().equalsIgnoreCase("sair"))
                return 0;
            int deletarId;
            try {
                deletarId = Integer.parseInt(entradaId);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido!");
                return escolhaMenu;
            }
            if (pessoaFisicaService.deletarPorId(deletarId) || pessoaJuridicaService.deletarPorId(deletarId)) {
                pessoaFisicaService.deletarPorId(deletarId);
                pessoaJuridicaService.deletarPorId(deletarId);
            } else {
                System.out.println("ID: " + deletarId + " não encontrado!");
            }
            pausar(5);
        }

        if (escolhaMenu == 6) {
            limparConsole();
            try {
                System.out.println("==================================================");
                System.out.println("                 Solicitar retirada de material");
                System.out.println("==================================================");
                System.out.print("Digite o seu ID cliente (ou sair): ");
                Integer clienteId = Integer.parseInt(sc.nextLine());

                if (clienteId.toString().trim().equalsIgnoreCase("sair")) {
                    return 0;
                }

                System.out.print("Endereço completo para retirada (ou sair): ");
                String enderecoRetirada = sc.nextLine();

                System.out.print("Data desejada para retirada [dd/MM/aaaa] (ou sair): ");
                LocalDate dataRetirada = LocalDate.parse(
                        sc.nextLine(), DateTimeFormatter.ofPattern("dd/MM/uuuu"));

                List<MaterialSolicitado> materiaisSolicitados = new ArrayList<>();
                boolean adicionarOutroMaterial;
                do {
                    System.out.print("Tipo do material (ou sair): ");
                    String tipoMaterial = sc.nextLine();
                    if (tipoMaterial.trim().equalsIgnoreCase("sair"))
                        return 0;
                    System.out.print("Quantidade em kg (ou sair): ");
                    BigDecimal quantidadeKg = new BigDecimal(sc.nextLine().replace(',', '.'));
                    if ((quantidadeKg).toString().trim().equalsIgnoreCase("sair"))
                        return 0;
                    materiaisSolicitados.add(new MaterialSolicitado(tipoMaterial, quantidadeKg));

                    System.out.print("Adicionar outro tipo de material? (s/n) : ");
                    adicionarOutroMaterial = sc.nextLine().trim().equalsIgnoreCase("s");
                } while (adicionarOutroMaterial);

                SolicitacaoRetirada solicitacao = new SolicitacaoRetirada(
                        clienteId, enderecoRetirada, dataRetirada);
                materiaisSolicitados.forEach(solicitacao::adicionarMaterial);

                int idSolicitacao = solicitacaoService.abrir(solicitacao);
                System.out.println("Solicitação #" + idSolicitacao + " aberta com status "
                        + StatusSolicitacaoRetirada.ABERTA + ".");
            } catch (NumberFormatException | DateTimeParseException erro) {
                System.out.println("ID, quantidade ou data inválida: " + erro.getMessage());
            } catch (IllegalArgumentException | IllegalStateException erro) {
                System.out.println("Não foi possível abrir a solicitação: " + erro.getMessage());
            }
            pausar(5);
        }

        if (escolhaMenu == 7) {
            limparConsole();
            try {
                System.out.print("Digite o seu ID do cliente: ");
                Integer clienteId = Integer.parseInt(sc.nextLine());
                if (clienteId.toString().trim().equalsIgnoreCase("sair")) {
                    return 0;
                }

                List<SolicitacaoRetirada> solicitacoes = solicitacaoService
                        .listarPorCliente(clienteId);

                if (solicitacoes.isEmpty()) {
                    System.out.println("Nenhuma solicitação encontrada para esse ID de cliente.");
                } else {
                    for (SolicitacaoRetirada solicitacao : solicitacoes) {
                        System.out.println("\nSolicitação #" + solicitacao.getId()
                                + " | Status: " + solicitacao.getStatus()
                                + " | Abertura: " + solicitacao.getDataAbertura()
                                + " | Retirada desejada: " + solicitacao.getDataRetirada());
                        System.out.println("Endereço: " + solicitacao.getEnderecoRetirada());
                        System.out.println("Materiais:");
                        solicitacao.getMateriais().forEach(material -> System.out.println("- " + material.getTipo()
                                + ": " + material.getPesoKg() + " kg"));
                    }
                }
            } catch (NumberFormatException erro) {
                System.out.println("ID de cliente inválido.");
            } catch (IllegalArgumentException | IllegalStateException erro) {
                System.out.println("Não foi possível consultar as solicitações: " + erro.getMessage());
            }
            pausar(5);
        }

        return escolhaMenu;
    }
}