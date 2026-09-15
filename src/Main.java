
import java.util.Locale;
import java.util.Scanner;

import conexao.ConexaoBanco;
import entities.Cliente;
import entities.Endereco;
import service.ClienteService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        ClienteService clienteService = new ClienteService();

        if (ConexaoBanco.obterConexao() != null) {
            System.out.println("Banco de dados conectado com sucesso! ");
        } else {
            System.out.println("Erro na conexão com o banco de dados");
        }

        boolean controlador = true;
        while (controlador) {

            System.out.println("Menu: ");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("0 - Sair");
            String opcao = sc.nextLine();

            if (opcao.equals("0")) {
                controlador = false;
            }

            // Cadastro cliente
            if (opcao.equals("1")) {
                System.out.print("Digite o nome do cliente: ");
                String nomeCliente = sc.nextLine();
                System.out.print("Digite o CPF: ");
                String cpfCliente = sc.nextLine();
                System.out.print("Digite o número de telefone: ");
                String telefoneCliente = sc.nextLine();
                System.out.println("Digite os dados do seu endereço: ");
                System.out.print("Nome da rua: ");
                String nomeRua = sc.nextLine();
                System.out.print("Nome do bairro: ");
                String nomeBairro = sc.nextLine();
                System.out.print("Número do CEP:");
                String numeroCep = sc.nextLine();

                try {
                    Endereco endereco = new Endereco(nomeRua, nomeBairro, numeroCep);
                    Cliente cliente = new Cliente(nomeCliente, cpfCliente, telefoneCliente, endereco);
                    clienteService.validarFormulario(cliente);

                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }

            }
        }

        sc.close();
    }
}
