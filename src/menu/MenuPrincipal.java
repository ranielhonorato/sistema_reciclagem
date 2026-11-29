package menu;

import entities.Admin;
import entities.Usuario;

public class MenuPrincipal {
    public static void main(String[] args) {
        MenuLogin menuLogin = new MenuLogin();

        var usuario = menuLogin.executar();
        if (usuario == null) {
            System.out.println("Programa encerrado.");
        }

        
    }
}