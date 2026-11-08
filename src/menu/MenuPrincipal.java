package menu;

import static util.LeitorDadosUtil.sc;

public class MenuPrincipal {
    public static String executar() {
        String opcao = "";
        do {
            try {
                System.out.println("\n========== Menu ==========");
                System.out.println("1 - Menu cliente");
                System.out.println("2 - Menu Operações (Ordem de Serviço)");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                opcao = sc.nextLine();

                if (opcao.equals("1")) {
                    MenuCliente.executar();
                    MenuCadastroCliente.executar();
                } else if (opcao.equals("2")) {
                    MenuOperacoes.executar();
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (!opcao.equals("0"));

        return opcao;
    }
}