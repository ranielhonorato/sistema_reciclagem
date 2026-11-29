package menu;
import java.util.Scanner;
import service.AdminService;
import service.UsuarioService;
import util.Modificar;

public class MenuLogin {

    public void menu(){
        System.out.println("==================================================");
            System.out.println("                      LOGIN");
            System.out.println("==================================================");
            System.out.println("[1] - Administrador");
            System.out.println("[2] - Funcionario");
            System.out.println("[0] = Sair");
            System.out.println("==================================================");
            System.out.print("Opção: ");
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
                menu();
                op = sc.nextLine().trim();

                if (op.equals("0")) {
                    return null;
                }

                if (op.equals("1") || op.equals("2")) {
                    break;
                } else {
                    System.out.println("Escolha uma das três opções.");
                    md.pausar(2);
                    md.limparConsole();
                }
            }

            while (true) {
                System.out.println("==============================================");
                System.out.print("Usuario: ");
                nomeUsuario = sc.nextLine().trim();
            
                if (nomeUsuario.isEmpty()) {
                    System.out.println("O nome de usuário não pode ser vazio.");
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
                            md.pausar(2);
                            md.limparConsole();
                            break;
                        }

                    case "2":
                        if (userService.verificarLogin(nomeUsuario, senha)){
                            return userService.getUsuarioPorNome(nomeUsuario);
                        } else {
                            System.out.println("Nome de usuário ou senha incorretos.");
                            md.pausar(2);
                            md.limparConsole();
                            break;
                        }

                default:
                    throw new AssertionError();
                }
            }
        }
    }
}