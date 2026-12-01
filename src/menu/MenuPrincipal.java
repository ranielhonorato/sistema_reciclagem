package menu;

import static util.Modificar.pausar;

import conexao.ConexaoBanco;
import entities.Admin;
import entities.Usuario;
import util.criarTabelas;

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
        try {
            ConexaoBanco.inicializarConfiguracao();
        } catch (IllegalStateException erro) {
            System.err.println("Não foi possível iniciar o sistema: " + erro.getMessage());
            return;
        }

        if (!criarTabelas.criar()) {
            System.err.println("O sistema será encerrado porque não foi possível preparar o banco.");
            return;
        }

        pausar(3);
        new MenuPrincipal().executar();
    }
}
