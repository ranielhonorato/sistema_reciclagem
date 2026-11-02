package menu;
import entities.Cargo;
import java.util.List;
import java.util.Scanner;
import repository.CargoRepository;
import service.CargoService;

public class MenuDeletarCargo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==========================================================");
        System.out.println("                    Deletando Cargo");
        System.out.println("==========================================================");

        CargoRepository cr = new CargoRepository();
        CargoService cargoService = new CargoService(cr);
        List<Cargo> cg = cargoService.listarTodosOsCargos();
        while (true) {

        if (!cg.isEmpty()) {
            for (Cargo x : cg) {
                System.out.println("ID: " + cargoService.getIDCargo(x));
                System.out.println("Cargo: " + x.getNomeCargo());
                System.out.println("Salário: " + x.getValorSalario());
                System.out.println("a**********************************************************");
            }
            System.out.print("Informe o ID do cargo que você deseja deletar: ");
            String idS = sc.next();
            if (idS.toLowerCase().equals("sair")) {
                break;
            } else {

                int id = Integer.parseInt(idS);
                cargoService.deletarCargo(id);
            }

        } else {
            System.out.print("Não há nenhum cargo cadastrado no sistema.");
            break;
            }
        }
    }
}