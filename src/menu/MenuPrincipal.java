package menu;

import static util.LeitorDadosUtil.sc;

public class MenuPrincipal {
    public static String executar() {
        String opcao = "";

        do {
            try {

                System.out.println("========== Menu ==========");
                System.out.println("1 - Cadastrar cliente");
                System.out.println("0 - Sair");
                opcao = sc.nextLine();

                if (opcao.equals("1")) {
                    MenuCadastroCliente.executar();
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (!opcao.equals("0"));

        return opcao;
    }
}
