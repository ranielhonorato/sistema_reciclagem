package menu;

import java.sql.Connection;
import java.util.Scanner;
import conexao.ConexaoBanco;
import entities.Admin;
import service.AdminService;
import util.ValidadorDadosUtil;
import static util.Modificar.limparConsole;
import static util.Modificar.pausar;

public class MenuAdministrador {

    public void executar() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("               Menu de Administradores");
            System.out.println("==================================================");
            System.out.println("[1] - Cadastrar administrador");
            System.out.println("[2] - Editar administrador");
            System.out.println("[3] - Deletar administrador");
            System.out.println("[0] - Voltar");
            System.out.println("==================================================");
            System.out.print("Informe o número ou nome da opção: ");

            String opcao = scanner.nextLine().trim();

            if (opcao.equals("0") || opcao.equalsIgnoreCase("voltar")
                    || opcao.equalsIgnoreCase("sair")) {
                return;
            }

            if (opcao.equals("1") || opcao.equalsIgnoreCase("cadastrar")) {
                menuCadastrarAdministrador();
                continue;
            }
            if (opcao.equals("2") || opcao.equalsIgnoreCase("editar")) {
                menuEditarAdministrador();
                continue;
            }
            if (opcao.equals("3") || opcao.equalsIgnoreCase("deletar")
                    || opcao.equalsIgnoreCase("excluir")) {
                menuDeletarAdministrador();
                continue;
            }

            System.out.println("Opção inválida. Tente novamente.");
            pausar(3);
        }
    }

    public void menuEditarAdministrador() {
        AdminService adminService = new AdminService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("          Editando Administrador");
            System.out.println("==================================================");
            System.out.print("Informe o ID ou nome do administrador (ou 'sair'): ");
            String identificador = scanner.nextLine().trim();

            if (identificador.equalsIgnoreCase("sair")) {
                break;
            }

            Admin admin = buscarAdministrador(adminService, identificador);
            if (admin == null) {
                System.out.println("Administrador não encontrado.");
                pausar(3);
                continue;
            }

            System.out.println("Administrador selecionado: " + admin.getNomeUsuario());
            System.out.println("[1] - Nome de usuário");
            System.out.println("[2] - Senha");
            System.out.println("[0] - Cancelar");
            System.out.print("Informe o campo que deseja editar: ");
            String opcao = scanner.nextLine().trim();

            if (opcao.equals("0") || opcao.equalsIgnoreCase("cancelar")) {
                continue;
            }

            if (opcao.equals("1") || opcao.equalsIgnoreCase("nome")
                    || opcao.equalsIgnoreCase("usuario")) {
                System.out.print("Novo nome de usuário (ou 'sair'): ");
                String novoUsuario = scanner.nextLine().trim();

                if (novoUsuario.equalsIgnoreCase("sair")) {
                    continue;
                }
                if (novoUsuario.isBlank()) {
                    System.out.println("O nome de usuário não pode ser vazio.");
                    pausar(3);
                    continue;
                }
                if (adminService.getAdminPorNome(novoUsuario) != null) {
                    System.out.println("Já existe um administrador com esse nome de usuário.");
                    pausar(3);
                    continue;
                }

                boolean editado = adminService.editarCampo(
                        admin.getIdAdmin(), "usuario", novoUsuario);
                System.out.println(editado
                        ? "Nome de usuário editado com sucesso."
                        : "Não foi possível editar o administrador.");

            } else if (opcao.equals("2") || opcao.equalsIgnoreCase("senha")) {
                String novaSenha;
                while (true) {
                    System.out.print("Nova senha (ou 'sair'): ");
                    novaSenha = scanner.nextLine().trim();

                    if (novaSenha.equalsIgnoreCase("sair")) {
                        break;
                    }
                    if (ValidadorDadosUtil.validarSenha(novaSenha)) {
                        break;
                    }
                    System.out.println(
                            "A senha deve ter 8 caracteres, letra maiúscula, letra minúscula e número.");
                    pausar(3);
                }

                if (novaSenha.equalsIgnoreCase("sair")) {
                    continue;
                }

                boolean editado = adminService.editarCampo(
                        admin.getIdAdmin(), "senha", novaSenha);
                System.out.println(editado
                        ? "Senha editada com sucesso."
                        : "Não foi possível editar o administrador.");
            } else {
                System.out.println("Opção inválida.");
                pausar(3);
            }
        }
    }

    public void menuDeletarAdministrador() {
        AdminService adminService = new AdminService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("          Deletando Administrador");
            System.out.println("==================================================");
            System.out.print("Informe o ID ou nome do administrador (ou 'sair'): ");
            String identificador = scanner.nextLine().trim();

            if (identificador.equalsIgnoreCase("sair")) {
                break;
            }

            Admin admin = buscarAdministrador(adminService, identificador);
            if (admin == null) {
                System.out.println("Administrador não encontrado.");
                pausar(3);
                continue;
            }

            System.out.print("Confirmar exclusão de \"" + admin.getNomeUsuario()
                    + "\"? (s/n): ");
            String confirmacao = scanner.nextLine().trim();
            if (!confirmacao.equalsIgnoreCase("s")
                    && !confirmacao.equalsIgnoreCase("sim")) {
                System.out.println("Exclusão cancelada.");
                continue;
            }

            boolean deletado = adminService.deletarAdmin(admin.getIdAdmin());
            System.out.println(deletado
                    ? "Administrador deletado com sucesso."
                    : "Não foi possível deletar o administrador.");
        }
    }

    private Admin buscarAdministrador(AdminService adminService, String identificador) {
        if (identificador.matches("\\d+")) {
            return adminService.getAdminPorID(Integer.parseInt(identificador));
        }
        return adminService.getAdminPorNome(identificador);
    }

    public void menuCadastrarAdministrador() {
        AdminService adminService = new AdminService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("       Cadastrando Novo Administrador");
            System.out.println("==================================================");
            System.out.print("Informe o nome do usuário: ");
            String nomeUsuario = scanner.nextLine().trim();

            if (nomeUsuario.isEmpty()) {
                System.out.println("O nome de usuário não pode ser vazio.");
                pausar(3);
                continue;
            }
            if (nomeUsuario.equalsIgnoreCase("sair")) {
                break;
            }
            if (adminService.getAdminPorNome(nomeUsuario) != null) {
                System.out.println("Já existe um administrador com esse nome de usuário.");
                pausar(3);
                continue;
            }

            String senha;
            while (true) {
                System.out.print("Informe a senha (ou 'sair'): ");
                senha = scanner.nextLine().trim();

                if (senha.equalsIgnoreCase("sair")) {
                    break;
                }
                if (ValidadorDadosUtil.validarSenha(senha)) {
                    break;
                }
                System.out.println("A senha deve ter 8 caracteres, letra maiúscula, letra minúscula e número.");
                pausar(3);
            }

            if (senha.equalsIgnoreCase("sair")) {
                break;
            }

            Connection conn = ConexaoBanco.obterConexao();
            if (conn == null) {
                System.out.println("Não foi possível abrir a conexão com o banco de dados.");
                break;
            }

            try {
                Admin admin = new Admin(nomeUsuario, senha);
                int idGerado = adminService.cadastrar(conn, admin);
                System.out.println("Administrador cadastrado com sucesso. ID: " + idGerado);
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            } finally {
                try {
                    conn.close();
                } catch (java.sql.SQLException e) {
                    System.out.println("Erro ao fechar a conexão: " + e.getMessage());
                }
            }
        }

    }

    public void MenuCadastrarAdministrador() {
        menuCadastrarAdministrador();
    }

    public static void main(String[] args) {
        MenuAdministrador ma = new MenuAdministrador();
        ma.executar();
    }
}
