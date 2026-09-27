import java.util.Locale;
import java.util.Scanner;

import conexao.ConexaoBanco;
import entities.PessoaFisica;
import entities.Endereco;
import service.PessoaFisicaService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        PessoaFisicaService pessoaFisicaService = new PessoaFisicaService();

        if (ConexaoBanco.obterConexao() != null) {
            System.out.println("Banco de dados conectado com sucesso! ");
        } else {
            System.out.println("Erro na conexão com o banco de dados");
        }

        String opcao;
        do {
            System.out.println("Menu: ");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("0 - Sair");
            opcao = sc.nextLine();

            // Cadastro cliente
            if (opcao.equals("1")) {
                System.out.println("Cadastrar cliente pessoa física ou pessoa jurídica? [PF | PJ]");
                String tipoCliente = sc.nextLine().toLowerCase().trim();

                if (!tipoCliente.equals("pf") && !tipoCliente.equals("pj")) {
                    do {
                        System.out.println("Tipo de cliente inválido, tente novamente!");
                        System.out.println("Digite o tipo de cliente [PF | PJ]");
                        tipoCliente = sc.nextLine().toLowerCase().trim();
                    } while (!tipoCliente.equals("pf") && !tipoCliente.equals("pj"));
                }

                if (tipoCliente.equals("pf")) {
                    try {
                        String nome = "";
                        String cpf = "";
                        String telefone = "";
                        String nomeRua = "";
                        String nomeBairro = "";
                        String numeroCep = ";";
                        String email = "";
                        
                        System.out.println("\n Iniciando o cadastro do cliente!\n ");
                        while (true) {
                            System.out.print("Digite o nome do cliente: ");
                            nome = sc.nextLine();
                            try {
                                pessoaFisicaService.validarNome(nome);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        while (true) {
                            System.out.print("Digite o seu CPF sem pontos: ");
                            cpf = sc.nextLine();

                            try {
                                pessoaFisicaService.validarCpf(cpf);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }

                        System.out.print("Digite o número de telefone: ");
                        telefone = sc.nextLine();

                        while (true) {
                            System.out.print("Digite o seu e-mail: ");
                            email = sc.nextLine();
                            try {
                                pessoaFisicaService.validarEmail(email);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }

                        System.out.println("Digite os dados do seu endereço: ");
                        System.out.print("Nome da rua: ");
                        nomeRua = sc.nextLine();
                        System.out.print("Nome do bairro: ");
                        nomeBairro = sc.nextLine();
                        System.out.print("Número do CEP:");
                        numeroCep = sc.nextLine();

                        Endereco endereco = new Endereco(nomeRua, nomeBairro, numeroCep);
                        PessoaFisica pessoaFisica = new PessoaFisica(nome, cpf, telefone, email, endereco);

                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }
            }
        } while (opcao != "0");

        sc.close();
    }
}
