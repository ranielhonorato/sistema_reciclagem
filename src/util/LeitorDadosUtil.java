package util;

import entities.Endereco;
import entities.Telefone;
import repository.EnderecoRepository;
import repository.PessoaFisicaRepository;
import repository.PessoaJuridicaRepository;
import repository.TelefoneRepository;
import service.EnderecoService;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class LeitorDadosUtil {
    public static Scanner sc = new Scanner(System.in);
    private final PessoaFisicaService pessoaFisicaService;
    private final PessoaJuridicaService pessoaJuridicaService;
    private final EnderecoService enderecoService;
    private final ValidadorClienteUtil validadorClienteUtil;

    public LeitorDadosUtil() {
        this(
            new PessoaFisicaService(new PessoaFisicaRepository(new TelefoneRepository(), new EnderecoRepository())),
            new PessoaJuridicaService(new PessoaJuridicaRepository(new TelefoneRepository(), new EnderecoRepository())),
            new EnderecoService(),
            new ValidadorClienteUtil()
        );
    }
    
    public LeitorDadosUtil(PessoaFisicaService pessoaFisicaService, PessoaJuridicaService pessoaJuridicaService, EnderecoService enderecoService, ValidadorClienteUtil validadorClienteUtil) {
        this.pessoaFisicaService = pessoaFisicaService;
        this.pessoaJuridicaService = pessoaJuridicaService;
        this.enderecoService = enderecoService;
        this.validadorClienteUtil = validadorClienteUtil;
    }


    public String lerNome() {
        String nome;
        while (true) {
            nome = sc.nextLine();
            try {
                validadorClienteUtil.validarNome(nome);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return nome;
    }

    public Telefone lerTelefone() {
        String numeroTelefone;

        while (true) {
            numeroTelefone = sc.nextLine();
            try {
                validadorClienteUtil.validarTelefone(numeroTelefone);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return new Telefone(numeroTelefone);
    }

    public String lerEmail() {
        String email;
        while (true) {
            System.out.print("Digite o seu e-mail: ");
            email = sc.nextLine();
            try {
                validadorClienteUtil.validarEmail(email);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return email;
    }

    public double lerSalario() {
        double salario;
        while (true) {
            System.out.print("Informe o valor do salário: ");
            salario = sc.nextDouble();
            try {
                validadorClienteUtil.validarSalario(salario);
                break;
            } catch (IllegalArgumentException erro) {
                System.out.println(erro.getMessage());
            }
        }
        return salario;
    }

    public String lerCpf() {
        String cpf;
        while (true) {
            System.out.print("Digite apenas os numeros do seu CPF: ");
            cpf = sc.nextLine();

            try {
                validadorClienteUtil.validarCpf(cpf);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return cpf;
    }

    public String lerCnpj() {
        String cnpj;
        while (true) {
            System.out.print("Digite apenas os numeros do seu CNPJ: ");
            cnpj = sc.nextLine();

            try {
                validadorClienteUtil.validarCnpj(cnpj);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return cnpj;
    }

    public Endereco lerEndereco() {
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
                System.out.println(e.getMessage());
            }
        }
        return new Endereco(nomeRua, nomeBairro, numeroCep);
    }

    public LocalDate lerData() {
        String data;
        while (true) {
            try {
                System.out.print("Digite a data no formato [dd/MM/yyyy]: ");
                data = sc.nextLine();
                validadorClienteUtil.validarData(data);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        DateTimeFormatter formatacaoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return LocalDate.parse(data, formatacaoData);
    }
}

