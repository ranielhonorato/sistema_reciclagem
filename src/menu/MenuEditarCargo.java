package menu;

import entities.Cargo;
import java.util.List;
import java.util.Scanner;
import repository.CargoRepository;
import service.CargoService;
import util.LeitorDadosUtil;

public class MenuEditarCargo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LeitorDadosUtil leitor = new LeitorDadosUtil();
        CargoRepository cr = new CargoRepository();
        CargoService cargoService = new CargoService(cr);

        while (true) {
            System.out.println("\n\n==========================================================");
            System.out.println("                      Editando cargo");
            System.out.println("==========================================================");
            System.out.println("Qual informação você deseja editar? ");
            System.out.println("[1] Nome");
            System.out.println("[2] Descrição");
            System.out.println("[3] Salário");
            System.out.println("[4] Sair");
            System.out.println("==========================================================");
            System.out.println("Informe o número ou nome da informação que você deseja editar: ");
            String opcao = sc.nextLine().trim().toLowerCase();

            if (opcao.equals("4") || opcao.equals("sair")) {
                break;
            }

            boolean opcaoValida = opcao.equals("1") || opcao.equals("nome")
                    || opcao.equals("2") || opcao.equals("descricao") || opcao.equals("descrição")
                    || opcao.equals("3") || opcao.equals("salario") || opcao.equals("salário");

            if (!opcaoValida) {
                System.out.println("Informe o número ou nome referente a uma das opções.");
                continue;
            }

            List<Cargo> cargos = cargoService.listarTodosOsCargos();
            if (cargos.isEmpty()) {
                System.out.println("Não há nenhum cargo cadastrado no sistema.");
                break;
            }

            for (Cargo x : cargos) {
                System.out.println("ID: " + x.getIdCargo());     
                System.out.println("Cargo: " + x.getNomeCargo());
                System.out.println("Salário: " + x.getValorSalario());
                System.out.println("**********************************************************");
            }

            System.out.println("Informe ID do cargo que você deseja editar (ou 'sair'):");
            String opcao2 = sc.nextLine().trim();
            if (opcao2.equalsIgnoreCase("sair")) {
                break;
            }

            int id;
            try {
                id = Integer.parseInt(opcao2);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Digite um número.");
                continue;
            }

            System.out.println("**********************************************************");

            boolean editado;

            if (opcao.equals("1") || opcao.equals("nome")) {
                System.out.print("Novo nome: ");
                editado = cargoService.editarNomeCargo(id, leitor.lerNome());

            } else if (opcao.equals("2") || opcao.equals("descricao") || opcao.equals("descrição")) {
                System.out.print("Nova descrição: ");
                editado = cargoService.editarDescricaoCargo(id, leitor.lerNome());

            } else {
                editado = cargoService.editarSalarioCargo(id, leitor.lerSalario());
            }

            System.out.println(editado
                    ? "Cargo editado com sucesso."
                    : "Nenhum cargo com o ID " + id + " foi encontrado.");
        }
        sc.close();
    }
}