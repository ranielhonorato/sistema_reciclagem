package menu;

import java.text.Normalizer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import static util.Modificar.limparConsole;
import static util.Modificar.pausar;

public class MenuUsuarioAdministrador {

    private static final Map<Integer, String[]> OPCOES = new LinkedHashMap<>();

    static {
        OPCOES.put(0, new String[]{"sair", "exit", "fechar"});
        OPCOES.put(1, new String[]{"cargos", "cargo"});
        OPCOES.put(2, new String[]{"funcionarios", "funcionario"});
        OPCOES.put(3, new String[]{"administradores", "admins", "admin"});
        OPCOES.put(4, new String[]{"clientes", "cliente"});
        OPCOES.put(5, new String[]{"operacoes", "operacao", "operação", "operações"});
    }

    private static void exibirMenu() {
        System.out.println("==================================================");
        System.out.println("             Bem vindo, administrador");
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

    private static Integer lerOpcao(Scanner sc) {
        String entrada = sc.nextLine().trim();
        if (entrada.isEmpty()) return null;

        if (entrada.matches("\\d+")) {
            int n = Integer.parseInt(entrada);
            return OPCOES.containsKey(n) ? n : null;
        }

        String norm = normalizar(entrada);
        for (Map.Entry<Integer, String[]> e : OPCOES.entrySet()) {
            for (String alias : e.getValue()) {
                if (normalizar(alias).equals(norm)) {
                    return e.getKey();
                }
            }
        }
        return null;
    }

    private static String normalizar(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD)
        .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
        .toLowerCase()
        .replaceAll("\\s+", "");
    }

    private static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> new MenuCargo().executar();
            case 2 -> new MenuFuncionario().executar();
            case 3 -> new MenuAdministrador().executar();
            case 4 -> MenuCliente.executar();
            case 5 -> MenuOperacoes.executar();
            default -> System.out.println("Opção sem ação definida.");
        }
    }

    public void executar() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            limparConsole();
            exibirMenu();
            Integer opcao = lerOpcao(sc);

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

    public static void main(String[] args) {
        new MenuUsuarioAdministrador().executar();
    }
}