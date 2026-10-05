import entities.Endereco;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import entities.Telefone;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;
import util.LeitorDadosUtil;

import static util.LeitorDadosUtil.sc;


public class Main {
    public static void main(String[] args) {

        PessoaFisicaService pessoaFisicaService = new PessoaFisicaService();
        PessoaJuridicaService pessoaJuridicaService = new PessoaJuridicaService();
        Telefone telefone;
        Endereco endereco;

        int opcao;
        while (true) try {
            do {

                System.out.println("========== Menu ==========");
                System.out.println("1 - Cadastrar cliente");
                System.out.println("0 - Sair");
                opcao = Integer.parseInt(sc.nextLine());

                if (opcao == 1) {
                    System.out.println("\n========== CADASTRO DE CLIENTE ==========");
                    String nome = null;
                    String numeroTelefone = null;
                    String email = null;
                    String cpf = null;
                    String cnpj = null;

                    System.out.println("Escolha o tipo do cliente:");
                    System.out.println("1 - Pessoa física");
                    System.out.println("2 - Pessoa jurídica");
                    System.out.println("0 - Voltar");
                    int tipoCliente = Integer.parseInt(sc.nextLine());

                    if (tipoCliente == 0) {
                        continue;
                    }

                    if (tipoCliente != 1 && tipoCliente != 2) {
                        do {
                            System.out.println("\n========== CADASTRO DE CLIENTE ==========");
                            System.out.println("Escolha o tipo do cliente:");
                            System.out.println("1 - Pessoa física");
                            System.out.println("2 - Pessoa jurídica");
                            System.out.println("0 - Voltar");
                            tipoCliente = Integer.parseInt(sc.nextLine());
                        } while (tipoCliente != 1 && tipoCliente != 2 && tipoCliente != 0);
                    }

                    if (tipoCliente == 0) {
                        continue;
                    }

                    System.out.println("\n========== INICIANDO CADASTRO DO CLIENTE ==========");
                    nome = LeitorDadosUtil.lerNome();
                    telefone = LeitorDadosUtil.lerTelefone();
                    email = LeitorDadosUtil.lerEmail();

                    if (tipoCliente == 1) {
                        cpf = LeitorDadosUtil.lerCpf();
                    } else {
                        cnpj = LeitorDadosUtil.lerCnpj();
                    }

                    System.out.println("\n========== CADASTRO ENDEREÇO DO CLIENTE ==========");
                    endereco = LeitorDadosUtil.lerEndereco();

                    if (tipoCliente == 1) {
                        PessoaFisica pessoaFisica = new PessoaFisica(nome, cpf, telefone, email, endereco);
                        pessoaFisicaService.salvarPessoaFisica(pessoaFisica);
                    } else {
                        PessoaJuridica pessoaJuridica = new PessoaJuridica(nome, cnpj, telefone, email, endereco);
                        pessoaJuridicaService.salvarPessoaJuridica(pessoaJuridica);
                    }
                }
            } while (opcao != 0);
            break;
        } catch (NumberFormatException e){
            System.out.println("Opção inválida, tente novamente.");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        sc.close();
    }

}