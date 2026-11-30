package menu;
import java.util.Scanner;
import service.AdminService;
import service.UsuarioService;
import util.Modificar;
import static util.Modificar.limparConsole;

public class MenuLogin {

    public void exibirMenu(){
        System.out.println("==================================================");
        System.out.println("                      LOGIN");
        System.out.println("==================================================");
        System.out.println("[1] - Administrador");
        System.out.println("[2] - Funcionário");
        System.out.println("[0] - Sair");
        System.out.println("==================================================");
        System.out.print("Informe o número ou nome da opção: ");
    }

    public Object executar() {
        UsuarioService userService = new UsuarioService();
        AdminService adminService = new AdminService();
        Scanner sc = new Scanner(System.in);
        Modificar md = new Modificar();

        String nomeUsuario;
        String op;

        while (true) { 
            while (true) {
                limparConsole();
                exibirMenu();
                op = sc.nextLine().trim();

                if (op.equals("0") || op.equalsIgnoreCase("sair")
                        || op.equalsIgnoreCase("voltar")) {
                    return null;
                }

                if (op.equals("1") || op.equalsIgnoreCase("administrador")
                        || op.equalsIgnoreCase("admin")) {
                    op = "1";
                    break;
                }
                if (op.equals("2") || op.equalsIgnoreCase("funcionario")
                        || op.equalsIgnoreCase("funcionário")
                        || op.equalsIgnoreCase("usuario")
                        || op.equalsIgnoreCase("usuário")) {
                    op = "2";
                    break;
                }

                System.out.println("Opção inválida. Tente novamente.");
                md.pausar(3);
            }

            while (true) {
                limparConsole();
                exibirMenu();
                System.out.println();
                System.out.println("==================================================");
                System.out.print("Usuário (ou 'sair'): ");
                nomeUsuario = sc.nextLine().trim();
            
                if (nomeUsuario.isEmpty()) {
                    System.out.println("O nome de usuário não pode ser vazio.");
                    md.pausar(3);
                    continue;
                }
                if (nomeUsuario.equalsIgnoreCase("sair")) {
                    return null;
                }

                System.out.print("Senha: ");
                String senha = sc.nextLine().trim();
                if (senha.equalsIgnoreCase("sair")) {
                    return null;
                }

                switch (op) {
                    case "1":
                        if (adminService.verificarLogin(nomeUsuario, senha)) {
                            return adminService.getAdminPorNome(nomeUsuario);
                        } else {
                            System.out.println("Nome de usuário ou senha incorretos.");
                            md.pausar(3);
                            md.limparConsole();
                            break;
                        }

                    case "2":
                        if (userService.verificarLogin(nomeUsuario, senha)){
                            return userService.getUsuarioPorNome(nomeUsuario);
                        } else {
                            System.out.println("Nome de usuário ou senha incorretos.");
                            md.pausar(3);
                            md.limparConsole();
                            break;
                        }

                default:
                    throw new AssertionError();
                }
            }

        }
    }

    public static void main(String[] args) {
        new MenuLogin().executar();
    }
}