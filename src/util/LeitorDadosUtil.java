package util;

import entities.Endereco;
import entities.Telefone;
import service.EnderecoService;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;

import java.util.Scanner;

public class LeitorDadosUtil {
    public static Scanner sc = new Scanner(System.in);
    private static final PessoaFisicaService pessoaFisicaService = new PessoaFisicaService();
    private static final PessoaJuridicaService pessoaJuridicaService = new PessoaJuridicaService();
    private static final EnderecoService enderecoService = new EnderecoService();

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

    public static Telefone lerTelefone() {
        String numeroTelefone;

        while (true) {
            System.out.print("Digite o número de telefone: ");
            numeroTelefone = sc.nextLine();
            try {
                ValidadorClienteUtil.validarTelefone(numeroTelefone);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return new Telefone(numeroTelefone);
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

    public static String lerCnpj() {
        String cnpj;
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
        return cnpj;
    }

    public static Endereco lerEndereco() {
        String nomeRua;
        String nomeBairro;
        String numeroCep;
        while (true) {
            try {
                System.out.print("Nome da rua: ");
                nomeRua = sc.nextLine();
                enderecoService.validarNomeRua(nomeRua);

                System.out.print("Nome do bairro: ");
                nomeBairro = sc.nextLine();
                enderecoService.validarBairro(nomeBairro);

                System.out.print("Número do CEP: ");
                numeroCep = sc.nextLine();
                enderecoService.validarCep(numeroCep);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        return new Endereco(nomeRua, nomeBairro, numeroCep);
    }
}

