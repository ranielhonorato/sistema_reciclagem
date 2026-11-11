package util;

import entities.Endereco;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import entities.Telefone;
import entities.TelefoneFuncionario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class LeitorDadosUtil {
    public static Scanner sc = new Scanner(System.in);
    private final ValidadorDadosUtil ValidadorDadosUtil;

    public LeitorDadosUtil() {
        this.ValidadorDadosUtil = new ValidadorDadosUtil();
    }

    public String lerNome() {
        String nome;
        while (true) {
            nome = sc.nextLine();
            try {
                ValidadorDadosUtil.validarNome(nome);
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
            if (numeroTelefone.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarTelefone(numeroTelefone);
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
            if (email.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarEmail(email);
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
            if (String.valueOf(salario).trim().equalsIgnoreCase("sair"))
                break;
            try {
                ValidadorDadosUtil.validarSalario(salario);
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
                ValidadorDadosUtil.validarCpf(cpf);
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
                ValidadorDadosUtil.validarCnpj(cnpj);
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
                ValidadorDadosUtil.validarLogradouro(nomeRua);

                System.out.print("Nome do bairro: ");
                nomeBairro = sc.nextLine();
                ValidadorDadosUtil.validarBairro(nomeBairro);

                System.out.print("Número do CEP: ");
                numeroCep = sc.nextLine();
                ValidadorDadosUtil.validarCep(numeroCep);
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
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarNome(entrada);
                nomeCompleto = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (cpf == null) {
            System.out.print("CPF: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarCpf(entrada);
                cpf = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (matricula == null) {
            System.out.print("Matrícula: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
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
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarLogradouro(entrada);
                logradouro = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (numero == null) {
            System.out.print("Número da residência: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarNumeroResidencia(entrada);
                numero = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (complemento == null) {
            System.out.print("Complemento: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            complemento = entrada;
        }

        while (bairro == null) {
            System.out.print("Nome do bairro: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarBairro(entrada);
                bairro = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (cidade == null) {
            System.out.print("Cidade: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            cidade = entrada;
        }

        while (estado == null) {
            System.out.print("Estado: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarEstado(entrada);
                estado = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (cep == null) {
            System.out.print("Número do CEP: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarCep(entrada);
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
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                ValidadorDadosUtil.validarTelefone(entrada);
                numeroTelefone = entrada;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        while (matricula == null) {
            System.out.print("Informe o número da matricula: ");
            String entrada = sc.next();
            if (entrada.trim().equalsIgnoreCase("sair"))
                return null;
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
                ValidadorDadosUtil.validarData(data);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        DateTimeFormatter formatacaoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return LocalDate.parse(data, formatacaoData);
    }
}