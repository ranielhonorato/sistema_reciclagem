package util;

import entities.Endereco;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import entities.Telefone;
import entities.TelefoneFuncionario;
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
    private final ValidadorDadosUtil validadorClienteUtil;

    public LeitorDadosUtil() {
        this(
            new PessoaFisicaService(new PessoaFisicaRepository(new TelefoneRepository(), new EnderecoRepository())),
            new PessoaJuridicaService(new PessoaJuridicaRepository(new TelefoneRepository(), new EnderecoRepository())),
            new EnderecoService(),
            new ValidadorDadosUtil()
        );
    }
    
    public LeitorDadosUtil(PessoaFisicaService pessoaFisicaService, PessoaJuridicaService pessoaJuridicaService, EnderecoService enderecoService, ValidadorDadosUtil validadorClienteUtil) {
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
                Validador.validarLogradouro(nomeRua);

                System.out.print("Nome do bairro: ");
                nomeBairro = sc.nextLine();
                Validador.validarBairro(nomeBairro);

                System.out.print("Número do CEP: ");
                numeroCep = sc.nextLine();
                Validador.validarCep(numeroCep);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return new Endereco(nomeRua, nomeBairro, numeroCep);
    }

    public Funcionario lerFuncionario() {
        String nomeCompleto = null;
        String cpf = null;
        String matricula = null;

        while (nomeCompleto == null) {
            System.out.print("Nome completo: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                validadorClienteUtil.validarNome(entrada);
                nomeCompleto = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (cpf == null) {
            System.out.print("CPF: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                validadorClienteUtil.validarCpf(entrada);
                cpf = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (matricula == null) {
            System.out.print("Matrícula: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            if (!entrada.isBlank()) {
                matricula = entrada;
            } else {
                System.out.println("A matrícula não pode ser vazia.");
            }
        }

        return new Funcionario(nomeCompleto, cpf, matricula);
    }

    public EnderecoFuncionario lerEnderecoFuncionario() {
        String logradouro = null;
        String numero = null;
        String complemento = null;
        String bairro = null;
        String cidade = null;
        String estado = null;
        String cep = null;

        while (logradouro == null) {
            System.out.print("Logradouro: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                Validador.validarLogradouro(entrada);
                logradouro = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (numero == null) {
            System.out.print("Número da residência: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                Validador.validarNumeroResidencia(entrada);
                numero = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (complemento == null) {
            System.out.print("Complemento: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            complemento = entrada;
        }

        while (bairro == null) {
            System.out.print("Nome do bairro: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                Validador.validarBairro(entrada);
                bairro = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (cidade == null) {
            System.out.print("Cidade: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            cidade = entrada;
        }

        while (estado == null) {
            System.out.print("Estado: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                Validador.validarEstado(entrada);
                estado = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (cep == null) {
            System.out.print("Número do CEP: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                Validador.validarCep(entrada);
                cep = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return new EnderecoFuncionario(logradouro, numero, complemento, bairro, cidade, estado, cep);
    }

    public TelefoneFuncionario lerTelefoneFuncionario() {
        String numeroTelefone = null;
        String matricula = null;

        while (numeroTelefone == null) {
            System.out.print("Número de telefone: ");
            String entrada = sc.next();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            try {
                validadorClienteUtil.validarTelefone(entrada);
                numeroTelefone = entrada;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        while (matricula == null) {
            System.out.print("Informe o número da matricula: ");
            String entrada = sc.next();
            if (entrada.trim().equalsIgnoreCase("sair")) return null;
            matricula = entrada;
            break;
        }
        return new TelefoneFuncionario(matricula, numeroTelefone);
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

