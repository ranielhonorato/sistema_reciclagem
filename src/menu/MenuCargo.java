package menu;

import conexao.ConexaoBanco;
import entities.Cargo;
import java.sql.Connection;
import java.util.List;
import java.util.Scanner;
import repository.CargoRepository;
import service.CargoService;
import util.*;
import static util.Modificar.quebrarPorPalavras;

public class MenuCargo {
    public MenuCargo() {}

    public void MenuCadastrarCargo() {
        LeitorDadosUtil leitor = new LeitorDadosUtil();
        CargoRepository cr = new CargoRepository();  
        CargoService cargoService = new CargoService(cr);
        Connection conn = ConexaoBanco.obterConexao();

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
            int idGerado = cargoService.cadastrarCargo(conn, cargo);
            System.out.println("Cargo cadastrado com sucesso. ID: " + idGerado);
            System.out.println("**********************************************************");
        }
    }

    public void menuDeletarCargo() {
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

    public void menuEditarCargo() {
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

    public Cargo menuSelecionarCargo() {
        Scanner sc = new Scanner(System.in);
        CargoService cs = new CargoService();
        List<Cargo> listaCargos = cs.listarTodosOsCargos();

        System.out.println("======================================================");
        System.out.println("                Selecionando cargo:");
        System.out.println("======================================================");
        
        for (Cargo x: listaCargos) {
            System.out.println("ID: " + x.getIdCargo());
            System.out.println("Nome: " + x.getNomeCargo());
            System.out.println("Salário: " + x.getValorSalario());
            System.out.println();
            System.out.println("Descrição:");
            quebrarPorPalavras(x.getDescricao(), 50);
            System.out.println("======================================================");
        }

        while (true) {
            System.out.println("Informe o nome ou ID do cargo: ");
            String opcao = sc.nextLine().trim();
            if (opcao.equalsIgnoreCase("sair")) {
                return null;
            }

            Cargo cargoSelecionado;
            if (ValidadorDadosUtil.isNumeric(opcao)) {
                cargoSelecionado = cs.getCargoPorID(Integer.parseInt(opcao));
            } else {
                cargoSelecionado = cs.getCargoPorNome(opcao);
            }

            if (cargoSelecionado != null) {
                return cargoSelecionado;
            }

            System.out.println("Cargo não encontrado. Tente novamente.");
        }
    }

    public static void main(String[] args) {
        MenuCargo mc = new MenuCargo();
        Cargo x = mc.menuSelecionarCargo();
        System.out.println(x);
    }
}
