import menu.MenuCliente;
import menu.MenuPrincipal;

public class Main {
    public static void main(String[] args) {

        String opcaoMenuPrincipal = null;
        do {
            opcaoMenuPrincipal = MenuPrincipal.executar();
            if (opcaoMenuPrincipal.equals("1")) {
                Integer opcaoMenuCliente = MenuCliente.executar();
            }
        } while (!opcaoMenuPrincipal.equals("0"));
    }
}
