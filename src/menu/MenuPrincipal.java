package menu;
import entities.Admin;
import entities.Usuario;

public class MenuPrincipal {
    public void executar() {
        MenuLogin menuLogin = new MenuLogin();

        while (true) {
            Object usuarioAutenticado = menuLogin.executar();

            if (usuarioAutenticado == null) {
                return;
            }

            if (usuarioAutenticado instanceof Admin) {
                new MenuUsuarioAdministrador().executar();
            } else if (usuarioAutenticado instanceof Usuario) {
                new MenuUsuarioFuncionario().executar((Usuario) usuarioAutenticado);
            } else {
                System.out.println("Tipo de usuário não reconhecido.");
            }
        }
    }

    public static void main(String[] args) {
        new MenuPrincipal().executar();
    }
}
