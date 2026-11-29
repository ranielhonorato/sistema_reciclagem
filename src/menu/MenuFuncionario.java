package menu;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import conexao.ConexaoBanco;
import entities.Cargo;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import entities.TelefoneFuncionario;
import service.CargoService;
import service.EnderecoFuncionarioService;
import service.FuncionarioService;
import service.TelefoneFuncionarioService;
import util.ValidadorDadosUtil;

import static util.Modificar.limparConsole;

public class MenuFuncionario {

    public void executar() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("              Menu de Funcionários");
            System.out.println("==================================================");
            System.out.println("[1] - Cadastrar funcionário");
            System.out.println("[2] - Editar funcionário");
            System.out.println("[3] - Deletar funcionário");
            System.out.println("[0] - Voltar");
            System.out.println("==================================================");
            System.out.print("Informe o número ou nome da opção: ");

            String opcao = scanner.nextLine().trim();

            if (opcao.equals("0") || opcao.equalsIgnoreCase("voltar")
                    || opcao.equalsIgnoreCase("sair")) {
                return;
            }
            if (opcao.equals("1") || opcao.equalsIgnoreCase("cadastrar")) {
                menuCadastrarFuncionario();
            } else if (opcao.equals("2") || opcao.equalsIgnoreCase("editar")) {
                menuEditarFuncionario();
            } else if (opcao.equals("3") || opcao.equalsIgnoreCase("deletar")
                    || opcao.equalsIgnoreCase("excluir")) {
                menuDeletarFuncionario();
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    public void menuCadastrarFuncionario() {
        Scanner scanner = new Scanner(System.in);
        FuncionarioService funcionarioService = new FuncionarioService();
        EnderecoFuncionarioService enderecoService = new EnderecoFuncionarioService();
        TelefoneFuncionarioService telefoneService = new TelefoneFuncionarioService();
        CargoService cargoService = new CargoService();
        MenuCargo menuCargo = new MenuCargo();

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("             Cadastrando Funcionário");
            System.out.println("==================================================");

            System.out.print("Nome completo (ou 'sair'): ");
            String nome = scanner.nextLine().trim();
            if (nome.equalsIgnoreCase("sair")) break;
            if (nome.isBlank()) {
                System.out.println("O nome não pode ser vazio.");
                continue;
            }

            String cpf;
            while (true) {
                System.out.print("CPF com 11 dígitos (ou 'sair'): ");
                cpf = scanner.nextLine().trim();
                if (cpf.equalsIgnoreCase("sair")) break;
                try {
                    new ValidadorDadosUtil().validarCpf(cpf);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
            if (cpf.equalsIgnoreCase("sair")) break;

            System.out.print("Matrícula (ou 'sair'): ");
            String matricula = scanner.nextLine().trim();
            if (matricula.equalsIgnoreCase("sair")) break;
            if (matricula.isBlank()) {
                System.out.println("A matrícula não pode ser vazia.");
                continue;
            }

            EnderecoFuncionario endereco = lerEndereco(scanner);
            if (endereco == null) break;

            String telefone;
            while (true) {
                System.out.print("Telefone com 11 dígitos (ou 'sair'): ");
                telefone = scanner.nextLine().trim();
                if (telefone.equalsIgnoreCase("sair")) break;
                try {
                    new ValidadorDadosUtil().validarTelefone(telefone);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
            if (telefone.equalsIgnoreCase("sair")) break;

            Cargo cargo = menuCargo.menuSelecionarCargo();
            if (cargo == null) break;

            Connection conn = ConexaoBanco.obterConexao();
            if (conn == null) {
                System.out.println("Não foi possível abrir a conexão com o banco de dados.");
                break;
            }

            try {
                conn.setAutoCommit(false);
                enderecoService.cadastrarEnderecoFuncionario(conn, endereco);
                Funcionario funcionario = new Funcionario(nome, cpf, matricula);
                int idGerado = funcionarioService.cadastrarFuncionario(
                        conn, funcionario, endereco, cargo);
                telefoneService.cadastrar(
                        conn, new TelefoneFuncionario(matricula, telefone));
                conn.commit();

                System.out.println("Funcionário cadastrado com sucesso. ID: " + idGerado);
            } catch (RuntimeException | SQLException e) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    System.out.println("Erro ao desfazer a operação: " + rollbackError.getMessage());
                }
                System.out.println("Erro ao cadastrar funcionário: " + e.getMessage());
            } finally {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.out.println("Erro ao fechar a conexão: " + e.getMessage());
                }
            }
        }
    }

    public void menuEditarFuncionario() {
        Scanner scanner = new Scanner(System.in);
        FuncionarioService funcionarioService = new FuncionarioService();

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("              Editando Funcionário");
            System.out.println("==================================================");
            System.out.print("Informe o ID do funcionário (ou 'sair'): ");
            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("sair")) break;

            int id;
            try {
                id = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Digite um número.");
                continue;
            }

            Funcionario funcionario = funcionarioService.getFuncionario(id);
            if (funcionario == null) {
                System.out.println("Funcionário não encontrado.");
                continue;
            }

            System.out.println("Funcionário selecionado: " + funcionario.getNomeCompleto());
            System.out.println("[1] - Nome completo");
            System.out.println("[2] - CPF");
            System.out.println("[0] - Cancelar");
            System.out.print("Informe o campo que deseja editar: ");
            String opcao = scanner.nextLine().trim();

            if (opcao.equals("0") || opcao.equalsIgnoreCase("cancelar")) continue;

            boolean editado = false;
            if (opcao.equals("1") || opcao.equalsIgnoreCase("nome")) {
                System.out.print("Novo nome completo (ou 'sair'): ");
                String novoNome = scanner.nextLine().trim();
                if (novoNome.equalsIgnoreCase("sair")) continue;
                if (novoNome.isBlank()) {
                    System.out.println("O nome não pode ser vazio.");
                    continue;
                }
                editado = funcionarioService.editarCampo(id, "nomeCompleto", novoNome);
            } else if (opcao.equals("2") || opcao.equalsIgnoreCase("cpf")) {
                String novoCpf;
                while (true) {
                    System.out.print("Novo CPF com 11 dígitos (ou 'sair'): ");
                    novoCpf = scanner.nextLine().trim();
                    if (novoCpf.equalsIgnoreCase("sair")) break;
                    try {
                        new ValidadorDadosUtil().validarCpf(novoCpf);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                if (novoCpf.equalsIgnoreCase("sair")) continue;
                editado = funcionarioService.editarCampo(id, "cpf", novoCpf);
            } else {
                System.out.println("Opção inválida.");
                continue;
            }

            System.out.println(editado
                    ? "Funcionário editado com sucesso."
                    : "Não foi possível editar o funcionário.");
        }
    }

    public void menuDeletarFuncionario() {
        Scanner scanner = new Scanner(System.in);
        FuncionarioService funcionarioService = new FuncionarioService();

        while (true) {
            limparConsole();
            System.out.println("==================================================");
            System.out.println("             Deletando Funcionário");
            System.out.println("==================================================");
            System.out.print("Informe o ID do funcionário (ou 'sair'): ");
            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("sair")) break;

            int id;
            try {
                id = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Digite um número.");
                continue;
            }

            Funcionario funcionario = funcionarioService.getFuncionario(id);
            if (funcionario == null) {
                System.out.println("Funcionário não encontrado.");
                continue;
            }

            System.out.print("Confirmar exclusão de \"" + funcionario.getNomeCompleto()
                    + "\"? (s/n): ");
            String confirmacao = scanner.nextLine().trim();
            if (!confirmacao.equalsIgnoreCase("s")
                    && !confirmacao.equalsIgnoreCase("sim")) {
                System.out.println("Exclusão cancelada.");
                continue;
            }

            boolean deletado = funcionarioService.deletarFuncionario(id);
            System.out.println(deletado
                    ? "Funcionário deletado com sucesso."
                    : "Não foi possível deletar o funcionário.");
        }
    }

    private EnderecoFuncionario lerEndereco(Scanner scanner) {
        System.out.print("Logradouro (ou 'sair'): ");
        String logradouro = scanner.nextLine().trim();
        if (logradouro.equalsIgnoreCase("sair")) return null;

        System.out.print("Número (ou 'sair'): ");
        String numero = scanner.nextLine().trim();
        if (numero.equalsIgnoreCase("sair")) return null;

        System.out.print("Complemento (ou 'sair'): ");
        String complemento = scanner.nextLine().trim();
        if (complemento.equalsIgnoreCase("sair")) return null;

        System.out.print("Bairro (ou 'sair'): ");
        String bairro = scanner.nextLine().trim();
        if (bairro.equalsIgnoreCase("sair")) return null;

        System.out.print("Cidade (ou 'sair'): ");
        String cidade = scanner.nextLine().trim();
        if (cidade.equalsIgnoreCase("sair")) return null;

        System.out.print("Estado/UF (ou 'sair'): ");
        String estado = scanner.nextLine().trim();
        if (estado.equalsIgnoreCase("sair")) return null;

        String cep;
        while (true) {
            System.out.print("CEP (ou 'sair'): ");
            cep = scanner.nextLine().trim();
            if (cep.equalsIgnoreCase("sair")) return null;
            try {
                ValidadorDadosUtil.validarCep(cep);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return new EnderecoFuncionario(
                logradouro, numero, complemento, bairro, cidade, estado, cep);
    }

    public static void main(String[] args) {
        MenuFuncionario menu = new MenuFuncionario();
        menu.executar();
    }
}
