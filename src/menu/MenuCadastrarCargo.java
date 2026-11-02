package menu;

import entities.Cargo;
import repository.CargoRepository;
import service.CargoService;
import util.LeitorDadosUtil;

public class MenuCadastrarCargo {
    public static void main(String[] args) {
        LeitorDadosUtil leitor = new LeitorDadosUtil();
        CargoRepository cr = new CargoRepository();  
        CargoService cargoService = new CargoService(cr);

        System.out.println("==========================================================");
        System.out.println("                    Cadastrando Cargo");
        System.out.println("==========================================================");

        while (true) {
            System.out.print("Nome do cargo (ou 'sair' para encerrar): ");
            String nome = leitor.lerNome();
            if (nome.equalsIgnoreCase("sair")) {
                break;
            }

            System.out.print("Descrição do cargo: ");
            String descricao = leitor.lerNome();
            if (descricao.equalsIgnoreCase("sair")) {
                break;
            }

            double salario = leitor.lerSalario();

            Cargo cargo = new Cargo(nome, salario, descricao);
            int idGerado = cargoService.cadastrarCargo(cargo);
            System.out.println("Cargo cadastrado com sucesso. ID: " + idGerado);
            System.out.println("**********************************************************");
        }
    }
}