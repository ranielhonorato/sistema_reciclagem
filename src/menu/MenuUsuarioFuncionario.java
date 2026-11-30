package menu;

import entities.Cargo;
import entities.Funcionario;
import entities.Usuario;
import java.text.Normalizer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import service.CargoService;
import service.FuncionarioService;
import static util.Modificar.limparConsole;
import static util.Modificar.pausar;
import static util.Modificar.quebrarPorPalavras;

public class MenuUsuarioFuncionario {
    private static final Map<Integer, String[]> OPCOES = new LinkedHashMap<>();
    private static final Map<Integer, String[]> OPCOES_RH = new LinkedHashMap<>();
    private static final Map<Integer, String[]> OPCOES_ASSISTENTE_RH = new LinkedHashMap<>();
    private static final Map<Integer, String[]> OPCOES_COMERCIAL = new LinkedHashMap<>();
    private static final Map<Integer, String[]> OPCOES_OPERACOES = new LinkedHashMap<>();
    private static final Map<Integer, String[]> OPCOES_ADMINISTRATIVO_FINANCEIRO = new LinkedHashMap<>();

    static {
        OPCOES.put(0, new String[]{"sair", "exit", "fechar"});
        OPCOES.put(1, new String[]{"cargos", "cargo"});
        OPCOES.put(2, new String[]{"funcionarios", "funcionario"});
        OPCOES.put(3, new String[]{"administradores", "admins", "admin"});
        OPCOES.put(4, new String[]{"clientes", "cliente"});
        OPCOES.put(5, new String[]{"operacoes", "operacao", "operação", "operações"});

        OPCOES_RH.put(0, new String[]{"sair", "exit", "fechar"});
        OPCOES_RH.put(1, new String[]{"cargos", "cargo"});
        OPCOES_RH.put(2, new String[]{"funcionarios", "funcionario"});

        OPCOES_ASSISTENTE_RH.put(0, new String[]{"sair", "exit", "fechar"});
        OPCOES_ASSISTENTE_RH.put(1, new String[]{"funcionarios", "funcionario"});
        OPCOES_ASSISTENTE_RH.put(2, new String[]{"consultar cargos", "cargos", "cargo"});

        OPCOES_COMERCIAL.put(0, new String[]{"sair", "exit", "fechar"});
        OPCOES_COMERCIAL.put(1, new String[]{"clientes", "cliente"});
        OPCOES_COMERCIAL.put(2, new String[]{"operacoes", "operacao", "operação", "operações"});

        OPCOES_OPERACOES.put(0, new String[]{"sair", "exit", "fechar"});
        OPCOES_OPERACOES.put(1, new String[]{"operacoes", "operacao", "operação", "operações"});

        OPCOES_ADMINISTRATIVO_FINANCEIRO.put(0, new String[]{"sair", "exit", "fechar"});
        OPCOES_ADMINISTRATIVO_FINANCEIRO.put(1, new String[]{"clientes", "cliente"});
        OPCOES_ADMINISTRATIVO_FINANCEIRO.put(2, new String[]{"consultas", "consulta"});
    }

    public void executar(Usuario usuario) {
        Cargo cargo = obterCargoFuncionario(usuario);
        if (cargo == null || cargo.getNomeCargo() == null) {
            System.out.println("Acesso negado. Não foi possível identificar o cargo do funcionário.");
            pausar(3);
            return;
        }

        String nomeCargo = normalizar(cargo.getNomeCargo());
        if (nomeCargo.equals(normalizar("Diretor Executivo (CEO)"))
                || nomeCargo.equals(normalizar("Gerente Geral"))) {
            executarMenuCompleto();
        } else if (nomeCargo.equals(normalizar("Gerente de Recursos Humanos"))) {
            executarMenuRecursosHumanos();
        } else if (nomeCargo.equals(normalizar("Assistente de RH"))) {
            executarMenuAssistenteRecursosHumanos();
        } else if (temCargoComercial(nomeCargo)) {
            executarMenuComercial();
        } else if (temCargoOperacional(nomeCargo)) {
            executarMenuOperacoes();
        } else if (nomeCargo.equals(normalizar("Assistente Administrativo e Financeiro"))) {
            executarMenuAdministrativoFinanceiro();
        } else {
            System.out.println("Acesso negado. Seu cargo não possui acesso a este menu.");
            pausar(3);
        }
    }

    private boolean temCargoComercial(String nomeCargoNormalizado) {
        return nomeCargoNormalizado.equals(normalizar("Gerente Comercial"))
                || nomeCargoNormalizado.equals(normalizar("Atendente / Assistente Comercial"))
                || nomeCargoNormalizado.equals(normalizar("Analista de Serviços e Coletas"));
    }

    private boolean temCargoOperacional(String nomeCargoNormalizado) {
        return nomeCargoNormalizado.equals(normalizar("Supervisor de Logística"))
                || nomeCargoNormalizado.equals(normalizar("Motorista de Coleta"))
                || nomeCargoNormalizado.equals(normalizar("Ajudante de Coleta"))
                || nomeCargoNormalizado.equals(normalizar("Gerente de Operações"))
                || nomeCargoNormalizado.equals(normalizar("Supervisor de Triagem"))
                || nomeCargoNormalizado.equals(normalizar("Operador de Máquinas"))
                || nomeCargoNormalizado.equals(normalizar("Auxiliar de Triagem"));
    }

    private Cargo obterCargoFuncionario(Usuario usuario) {
        if (usuario == null) {
            return null;
        }

        FuncionarioService funcionarioService = new FuncionarioService();
        Funcionario funcionario = funcionarioService.getFuncionario(usuario.getIdFuncionario());
        if (funcionario == null) {
            return null;
        }

        CargoService cargoService = new CargoService();
        return cargoService.getCargoPorID(funcionario.getIdCargo());
    }

    private void executarMenuCompleto() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            limparConsole();
            exibirMenuCompleto();
            Integer opcao = lerOpcao(scanner, OPCOES);

            if (opcao == null) {
                System.out.println("Opção inválida. Tente novamente.\n");
                pausar(3);
                continue;
            }

            if (opcao == 0) {
                System.out.println("Encerrando...");
                return;
            }

            executarOpcao(opcao);
        }
    }

    private void executarMenuRecursosHumanos() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            limparConsole();
            exibirMenuRecursosHumanos();
            Integer opcao = lerOpcao(scanner, OPCOES_RH);

            if (opcao == null) {
                System.out.println("Opção inválida. Tente novamente.\n");
                pausar(3);
                continue;
            }

            if (opcao == 0) {
                System.out.println("Encerrando...");
                return;
            }

            switch (opcao) {
                case 1 -> new MenuCargo().executar();
                case 2 -> new MenuFuncionario().executar();
                default -> System.out.println("Opção sem ação definida.");
            }
        }
    }

    private void executarMenuAssistenteRecursosHumanos() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            limparConsole();
            exibirMenuAssistenteRecursosHumanos();
            Integer opcao = lerOpcao(scanner, OPCOES_ASSISTENTE_RH);

            if (opcao == null) {
                System.out.println("Opção inválida. Tente novamente.\n");
                pausar(3);
                continue;
            }

            if (opcao == 0) {
                System.out.println("Encerrando...");
                return;
            }

            if (opcao == 1) {
                new MenuFuncionario().executar();
            } else if (opcao == 2) {
                consultarCargos(scanner);
            }
        }
    }

    private void executarMenuComercial() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            limparConsole();
            exibirMenuComercial();
            Integer opcao = lerOpcao(scanner, OPCOES_COMERCIAL);

            if (opcao == null) {
                System.out.println("Opção inválida. Tente novamente.\n");
                pausar(3);
                continue;
            }

            if (opcao == 0) {
                System.out.println("Encerrando...");
                return;
            }

            switch (opcao) {
                case 1 -> {
                    MenuCliente.executar();
                }
                case 2 -> MenuOperacoes.executar();
                default -> System.out.println("Opção sem ação definida.");
            }
        }
    }

    private void executarMenuOperacoes() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            limparConsole();
            exibirMenuOperacoes();
            Integer opcao = lerOpcao(scanner, OPCOES_OPERACOES);

            if (opcao == null) {
                System.out.println("Opção inválida. Tente novamente.\n");
                pausar(3);
                continue;
            }

            if (opcao == 0) {
                System.out.println("Encerrando...");
                return;
            }

            if (opcao == 1) {
                MenuOperacoes.executar();
            }
        }
    }

    private void executarMenuAdministrativoFinanceiro() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            limparConsole();
            exibirMenuAdministrativoFinanceiro();
            Integer opcao = lerOpcao(scanner, OPCOES_ADMINISTRATIVO_FINANCEIRO);

            if (opcao == null) {
                System.out.println("Opção inválida. Tente novamente.\n");
                pausar(3);
                continue;
            }

            if (opcao == 0) {
                System.out.println("Encerrando...");
                return;
            }

            switch (opcao) {
                case 1 -> {
                    MenuCliente.executar();
                }
                case 2 -> MenuOperacoes.menuConsultas();
                default -> System.out.println("Opção sem ação definida.");
            }
        }
    }

    private void consultarCargos(Scanner scanner) {
        limparConsole();
        System.out.println("==================================================");
        System.out.println("                  Cargos cadastrados");
        System.out.println("==================================================");

        List<Cargo> cargos = new CargoService().listarTodosOsCargos();
        if (cargos.isEmpty()) {
            System.out.println("Não há cargos cadastrados.");
        } else {
            for (Cargo cargo : cargos) {
                System.out.println("ID: " + cargo.getIdCargo());
                System.out.println("Nome: " + cargo.getNomeCargo());
                System.out.println("Salário: " + cargo.getValorSalario());
                System.out.println("Descrição:");
                quebrarPorPalavras(cargo.getDescricao(), 50);
                System.out.println("==================================================");
            }
        }

        System.out.print("Pressione Enter para voltar ao menu.");
        scanner.nextLine();
    }

    private static void exibirMenuCompleto() {
        System.out.println("==================================================");
        System.out.println("              Bem-vindo, Chefe");
        System.out.println("==================================================");
        System.out.println("[1] - Cargos");
        System.out.println("[2] - Funcionários");
        System.out.println("[3] - Administradores");
        System.out.println("[4] - Clientes");
        System.out.println("[5] - Operações");
        System.out.println("[0] - Sair");
        System.out.println("==================================================");
        System.out.print("Informe o número ou nome da opção: ");
    }

    private static void exibirMenuRecursosHumanos() {
        System.out.println("==================================================");
        System.out.println("             Bem-vindo, Gerente de RH");
        System.out.println("==================================================");
        System.out.println("[1] - Cargos");
        System.out.println("[2] - Funcionários");
        System.out.println("[0] - Sair");
        System.out.println("==================================================");
        System.out.print("Informe o número ou nome da opção: ");
    }

    private static void exibirMenuAssistenteRecursosHumanos() {
        System.out.println("==================================================");
        System.out.println("             Bem-vindo, Assistente de RH");
        System.out.println("==================================================");
        System.out.println("[1] - Funcionários");
        System.out.println("[2] - Consultar cargos");
        System.out.println("[0] - Sair");
        System.out.println("==================================================");
        System.out.print("Informe o número ou nome da opção: ");
    }

    private static void exibirMenuComercial() {
        System.out.println("==================================================");
        System.out.println("               Bem-vindo, Comercial");
        System.out.println("==================================================");
        System.out.println("[1] - Clientes");
        System.out.println("[2] - Operações");
        System.out.println("[0] - Sair");
        System.out.println("==================================================");
        System.out.print("Informe o número ou nome da opção: ");
    }

    private static void exibirMenuOperacoes() {
        System.out.println("==================================================");
        System.out.println("              Bem-vindo, equipe operacional");
        System.out.println("==================================================");
        System.out.println("[1] - Operações");
        System.out.println("[0] - Sair");
        System.out.println("==================================================");
        System.out.print("Informe o número ou nome da opção: ");
    }

    private static void exibirMenuAdministrativoFinanceiro() {
        System.out.println("==================================================");
        System.out.println("    Bem-vindo, Assistente Administrativo e Financeiro");
        System.out.println("==================================================");
        System.out.println("[1] - Clientes");
        System.out.println("[2] - Consultas de operações");
        System.out.println("[0] - Sair");
        System.out.println("==================================================");
        System.out.print("Informe o número ou nome da opção: ");
    }

    private static Integer lerOpcao(Scanner scanner, Map<Integer, String[]> opcoes) {
        String entrada = scanner.nextLine().trim();
        if (entrada.isEmpty()) {
            return null;
        }

        if (entrada.matches("\\d+")) {
            int numero = Integer.parseInt(entrada);
            return opcoes.containsKey(numero) ? numero : null;
        }

        String entradaNormalizada = normalizar(entrada);
        for (Map.Entry<Integer, String[]> opcao : opcoes.entrySet()) {
            for (String alias : opcao.getValue()) {
                if (normalizar(alias).equals(entradaNormalizada)) {
                    return opcao.getKey();
                }
            }
        }
        return null;
    }

    private static String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase()
                .replaceAll("\\s+", "");
    }

    private static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> new MenuCargo().executar();
            case 2 -> new MenuFuncionario().executar();
            case 3 -> new MenuAdministrador().executar();
            case 4 -> {
                MenuCliente.executar();
            }
            case 5 -> MenuOperacoes.executar();
            default -> System.out.println("Opção sem ação definida.");
        }
    }
}
