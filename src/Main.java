import entities.Endereco;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import enums.TipoPessoa;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;
import util.LeitorDadosUtil;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PessoaFisicaService pessoaFisicaService = new PessoaFisicaService();
        PessoaJuridicaService pessoaJuridicaService = new PessoaJuridicaService();

        int opcao;
        while (true) try {
            do {

                System.out.println("========== Menu ==========");
                System.out.println("1 - Cadastrar cliente");
                System.out.println("0 - Sair");
                opcao = Integer.parseInt(sc.nextLine());

                if (opcao == 1) {
                    System.out.println("\n========== CADASTRO DE CLIENTE ==========");
                    TipoPessoa tipoPessoa = null;
                    String nome = null;
                    String telefone = null;
                    String email = null;
                    String cpf = null;
                    String cnpj = null;
                    Endereco endereco = null;

                    System.out.println("Escolha o tipo do cliente:");
                    System.out.println("1 - Pessoa física");
                    System.out.println("2 - Pessoa jurídica");
                    System.out.println("0 - Voltar");
                    int tipoCliente = Integer.parseInt(sc.nextLine());

                    if (tipoCliente == 0) {
                        continue;
                    }

                    System.out.println("\n========== INICIANDO CADASTRO DO CLIENTE ==========");
                    if (tipoCliente != 1 && tipoCliente != 2 && tipoCliente != 0) {
                        do {
                            System.out.println("\n========== CADASTRO DE CLIENTE ==========");
                            System.out.println("Escolha o tipo do cliente:");
                            System.out.println("1 - Pessoa física");
                            System.out.println("2 - Pessoa jurídica");
                            tipoCliente = Integer.parseInt(sc.nextLine());
                        } while (tipoCliente != 1 && tipoCliente != 2);
                    }

                    nome = LeitorDadosUtil.lerNome();

                    telefone = LeitorDadosUtil.lerTelefone();

                    email = LeitorDadosUtil.lerEmail();

                    if (tipoCliente == 1) {
                        tipoPessoa = TipoPessoa.FISICA;
                        cpf = LeitorDadosUtil.lerCpf();
                    } else {
                        tipoPessoa = TipoPessoa.JURIDICA;
                        cnpj = LeitorDadosUtil.lerCpnj();
                    }

                    System.out.println("\n========== CADASTRO ENDEREÇO DO CLIENTE ==========");
                    endereco = LeitorDadosUtil.lerEndereco();

                    if (tipoCliente == 1) {
                        PessoaFisica pessoaFisica = new PessoaFisica(tipoPessoa, nome, cpf, telefone, email, endereco);
                        pessoaFisicaService.salvarPessoaFisica(pessoaFisica);
                    } else {
                        PessoaJuridica pessoaJuridica = new PessoaJuridica(tipoPessoa, nome, cnpj, telefone, email, endereco);
                        pessoaJuridicaService.salvarPessoaJuridica(pessoaJuridica);
                    }
                }
            } while (opcao != 0);
            break;
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        sc.close();
    }

}