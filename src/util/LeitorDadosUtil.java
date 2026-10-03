package util;

import entities.Endereco;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;

import java.util.Scanner;

public class LeitorDadosUtil {
    private static Scanner sc = new Scanner(System.in);
    private static PessoaFisicaService pessoaFisicaService = new PessoaFisicaService();
    private static PessoaJuridicaService pessoaJuridicaService = new PessoaJuridicaService();

    public static String lerNome() {
        String nome;
        while (true) {
            System.out.print("Digite o nome do cliente: ");
            nome = sc.nextLine();
            try {
                ValidadorClienteUtil.validarNome(nome);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return nome;
    }

    public static String lerTelefone() {
        String telefone;

        while (true) {
            System.out.print("Digite o número de telefone: ");
            telefone = sc.nextLine();
            try {
                ValidadorClienteUtil.validarTelefone(telefone);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return telefone;
    }

    public static String lerEmail() {
        String email;
        while (true) {
            System.out.print("Digite o seu e-mail: ");
            email = sc.nextLine();
            try {
                ValidadorClienteUtil.validarEmail(email);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return email;
    }

    public static String lerCpf() {
        String cpf;
        while (true) {
            System.out.print("Digite apenas os numeros do seu CPF: ");
            cpf = sc.nextLine();

            try {
                pessoaFisicaService.validarCpf(cpf);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return cpf;
    }

    public static String lerCpnj() {
        String cnpj = "";
        try {
            while (true) {
                System.out.print("Digite apenas os numeros do seu CNPJ: ");
                cnpj = sc.nextLine();

                try {
                    pessoaJuridicaService.validarCnpj(cnpj);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return cnpj;
    }

    public static Endereco lerEndereco() {
        String nomeRua;
        String nomeBairro;
        String numeroCep;

        System.out.print("Nome da rua: ");
        nomeRua = sc.nextLine();
        System.out.print("Nome do bairro: ");
        nomeBairro = sc.nextLine();
        System.out.print("Número do CEP:");
        numeroCep = sc.nextLine();

        Endereco endereco = new Endereco(nomeRua, nomeBairro, numeroCep);

        return endereco;
    }
}

