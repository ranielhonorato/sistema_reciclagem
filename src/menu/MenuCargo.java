package menu;

import conexao.ConexaoBanco;
import entities.Cargo;
import java.sql.Connection;
import java.util.List;
import java.util.Scanner;
import service.CargoService;
import util.ValidadorDadosUtil;
import static util.Modificar.quebrarPorPalavras;
import static util.Modificar.limparConsole;
import static util.Modificar.pausar;

public class MenuCargo {

    public void executar() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("                  Menu de Cargos");
            System.out.println("==================================================");
            System.out.println("[1] - Cadastrar cargo");
            System.out.println("[2] - Editar cargo");
            System.out.println("[3] - Deletar cargo");
            System.out.println("[4] - Visualizar todos os cargos");
            System.out.println("[0] - Voltar");
            System.out.println("==================================================");
            System.out.print("Informe o número ou nome da opção: ");

            String opcao = scanner.nextLine().trim();

            if (opcao.equals("0") || opcao.equalsIgnoreCase("voltar")
                    || opcao.equalsIgnoreCase("sair")) {
                return;
            }
            if (opcao.equals("1") || opcao.equalsIgnoreCase("cadastrar")) {
                menuCadastrarCargo();
            } else if (opcao.equals("2") || opcao.equalsIgnoreCase("editar")) {
                menuEditarCargo();
            } else if (opcao.equals("3") || opcao.equalsIgnoreCase("deletar")
                    || opcao.equalsIgnoreCase("excluir")) {
                menuDeletarCargo();
            } else if (opcao.equals("4") || opcao.equalsIgnoreCase("visualizar")
                    || opcao.equalsIgnoreCase("listar")) {
                menuVisualizarCargos(scanner);
            } else {
                System.out.println("Opção inválida. Tente novamente.");
                pausar(3);
            }
        }
    }

    private void menuVisualizarCargos(Scanner scanner) {
        limparConsole();
        System.out.println("==================================================");
        System.out.println("                 Cargos cadastrados");
        System.out.println("==================================================");

        List<Cargo> cargos = new CargoService().listarTodosOsCargos();
        if (cargos.isEmpty()) {
            System.out.println("Não há cargos cadastrados.");
        } else {
            for (Cargo cargo : cargos) {
                System.out.println("ID: " + cargo.getIdCargo());
                System.out.println("Nome: " + cargo.getNomeCargo());
                System.out.println("Salário: " + cargo.getValorSalario());
                System.out.println("Descrição:");
                quebrarPorPalavras(cargo.getDescricao(), 50);
                System.out.println("==================================================");
            }
        }

        System.out.print("Pressione Enter para voltar ao menu.");
        scanner.nextLine();
    }

    public void menuCadastrarCargo() {
        CargoService cargoService = new CargoService();
        Scanner scanner = new Scanner(System.in);
        ValidadorDadosUtil validador = new ValidadorDadosUtil();

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("                 Cadastrando Cargo");
            System.out.println("==================================================");
            System.out.print("Nome do cargo (ou 'sair'): ");
            String nome = scanner.nextLine().trim();
            if (nome.equalsIgnoreCase("sair")) {
                break;
            }
            if (nome.isBlank()) {
                System.out.println("O nome do cargo não pode ser vazio.");
                pausar(3);
                continue;
            }
            if (cargoService.getCargoPorNome(nome) != null) {
                System.out.println("Já existe um cargo com esse nome.");
                pausar(3);
                continue;
            }

            System.out.print("Descrição do cargo (ou 'sair'): ");
            String descricao = scanner.nextLine().trim();
            if (descricao.equalsIgnoreCase("sair")) {
                break;
            }
            if (descricao.isBlank()) {
                System.out.println("A descrição não pode ser vazia.");
                pausar(3);
                continue;
            }

            Double salario = lerSalario(scanner, validador);
            if (salario == null) {
                break;
            }

            Connection conn = ConexaoBanco.obterConexao();
            if (conn == null) {
                System.out.println("Não foi possível abrir a conexão com o banco de dados.");
                break;
            }

            try {
                Cargo cargo = new Cargo(nome, salario, descricao);
                int idGerado = cargoService.cadastrarCargo(conn, cargo);
                System.out.println("Cargo cadastrado com sucesso. ID: " + idGerado);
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

    public void menuEditarCargo() {
        Scanner scanner = new Scanner(System.in);
        CargoService cargoService = new CargoService();
        ValidadorDadosUtil validador = new ValidadorDadosUtil();

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("                   Editando Cargo");
            System.out.println("==================================================");
            System.out.print("Informe o ID ou nome do cargo (ou 'sair'): ");
            String identificador = scanner.nextLine().trim();
            if (identificador.equalsIgnoreCase("sair")) {
                break;
            }
            
            Cargo cargo = buscarCargo(cargoService, identificador);
            if (cargo == null) {
                System.out.println("Cargo não encontrado.");
                pausar(3);
                continue;
            }

            System.out.println("Cargo selecionado: " + cargo.getNomeCargo());
            System.out.println("[1] - Nome");
            System.out.println("[2] - Descrição");
            System.out.println("[3] - Salário");
            System.out.println("[0] - Cancelar");
            System.out.print("Informe o campo que deseja editar: ");
            String opcao = scanner.nextLine().trim();

            if (opcao.equals("0") || opcao.equalsIgnoreCase("cancelar")) {
                continue;
            }

            boolean editado = false;
            if (opcao.equals("1") || opcao.equalsIgnoreCase("nome")) {
                System.out.print("Novo nome (ou 'sair'): ");
                String novoNome = scanner.nextLine().trim();
                if (novoNome.equalsIgnoreCase("sair")) continue;
                if (novoNome.isBlank()) {
                    System.out.println("O nome não pode ser vazio.");
                    pausar(3);
                    continue;
                }
                if (cargoService.getCargoPorNome(novoNome) != null) {
                    System.out.println("Já existe um cargo com esse nome.");
                    pausar(3);
                    continue;
                }
                editado = cargoService.editarNomeCargo(cargo.getIdCargo(), novoNome);

            } else if (opcao.equals("2") || opcao.equalsIgnoreCase("descricao")
                    || opcao.equalsIgnoreCase("descrição")) {
                System.out.print("Nova descrição (ou 'sair'): ");
                String novaDescricao = scanner.nextLine().trim();
                if (novaDescricao.equalsIgnoreCase("sair")) continue;
                if (novaDescricao.isBlank()) {
                    System.out.println("A descrição não pode ser vazia.");
                    pausar(3);
                    continue;
                }
                editado = cargoService.editarDescricaoCargo(cargo.getIdCargo(), novaDescricao);

            } else if (opcao.equals("3") || opcao.equalsIgnoreCase("salario")
                    || opcao.equalsIgnoreCase("salário")) {
                Double novoSalario = lerSalario(scanner, validador);
                if (novoSalario == null) continue;
                editado = cargoService.editarSalarioCargo(cargo.getIdCargo(), novoSalario);
            } else {
                System.out.println("Opção inválida.");
                pausar(3);
                continue;
            }

            System.out.println(editado
                    ? "Cargo editado com sucesso."
                    : "Não foi possível editar o cargo.");
        }
    }

    public void menuDeletarCargo() {
        Scanner scanner = new Scanner(System.in);
        CargoService cargoService = new CargoService();

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("                   Deletando Cargo");
            System.out.println("==================================================");
            System.out.print("Informe o ID ou nome do cargo (ou 'sair'): ");
            String identificador = scanner.nextLine().trim();
            if (identificador.equalsIgnoreCase("sair")) break;

            Cargo cargo = buscarCargo(cargoService, identificador);
            if (cargo == null) {
                System.out.println("Cargo não encontrado.");
                pausar(3);
                continue;
            }

            System.out.print("Confirmar exclusão de \"" + cargo.getNomeCargo()
                    + "\"? (s/n): ");
            String confirmacao = scanner.nextLine().trim();
            if (!confirmacao.equalsIgnoreCase("s")
                    && !confirmacao.equalsIgnoreCase("sim")) {
                System.out.println("Exclusão cancelada.");
                continue;
            }

            boolean deletado = cargoService.deletarCargo(cargo.getIdCargo());
            System.out.println(deletado
                    ? "Cargo deletado com sucesso."
                    : "Não foi possível deletar o cargo.");
        }
    }

    private Cargo buscarCargo(CargoService cargoService, String identificador) {
        if (identificador.matches("\\d+")) {
            return cargoService.getCargoPorID(Integer.parseInt(identificador));
        }
        return cargoService.getCargoPorNome(identificador);
    }

    private Double lerSalario(Scanner scanner, ValidadorDadosUtil validador) {
        while (true) {
            System.out.print("Informe o salário (ou 'sair'): ");
            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("sair")) return null;

            try {
                double salario = Double.parseDouble(entrada);
                validador.validarSalario(salario);
                return salario;
            } catch (NumberFormatException e) {
                System.out.println("Salário inválido. Digite um número.");
                pausar(3);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                pausar(3);
            }
        }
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
            pausar(3);
        }
    }

    public static void main(String[] args) {
        MenuCargo mc = new MenuCargo();
        mc.executar();
    }
}
