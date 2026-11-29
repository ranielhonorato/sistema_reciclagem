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
    private final ValidadorDadosUtil validadorDadosUtil;

    public LeitorDadosUtil() {
        this.validadorDadosUtil = new ValidadorDadosUtil();
    }

    public String lerNome() {
        String nome;
        while (true) {
            nome = sc.nextLine();
            if (nome.equalsIgnoreCase("sair")) {
                return null;
            }

            try {
                validadorDadosUtil.validarNome(nome);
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
                validadorDadosUtil.validarTelefone(numeroTelefone);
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
            email = sc.nextLine();
            if (email.trim().equalsIgnoreCase("sair"))
                return null;
            try {
                validadorDadosUtil.validarEmail(email);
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
                validadorDadosUtil.validarSalario(salario);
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
            cpf = sc.nextLine();

            try {
                validadorDadosUtil.validarCpf(cpf);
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
            cnpj = sc.nextLine();

            try {
                validadorDadosUtil.validarCnpj(cnpj);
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

        while (true) {
            while (nomeCompleto == null) {
                System.out.print("Nome completo: ");
                String entrada = sc.nextLine();
                if (entrada.trim().equalsIgnoreCase("sair"))
                    break;
                try {
                    validadorDadosUtil.validarNome(entrada);
                    nomeCompleto = entrada;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        if (nomeCompleto == null) {
            break;}

        while (cpf == null) {
            System.out.print("CPF: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            try {
                validadorDadosUtil.validarCpf(entrada);
                cpf = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (cpf == null) {
            break;}

        while (matricula == null) {
            System.out.print("Matrícula: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            if (!entrada.isBlank()) {
                matricula = entrada;
            } else {
                System.out.println("A matrícula não pode ser vazia.");
            }
        }

        if (matricula == null) {
            break;}

        return new Funcionario(nomeCompleto, cpf, matricula);
        }

        return null;
    }

    
    public EnderecoFuncionario lerEnderecoFuncionario() {
        String logradouro = null;
        String numero = null;
        String complemento = null;
        String bairro = null;
        String cidade = null;
        String estado = null;
        String cep = null;

        while (true) { 
        while (logradouro == null) {
            System.out.print("Logradouro: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            try {
                ValidadorDadosUtil.validarLogradouro(entrada);
                logradouro = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (logradouro == null) {
            break;}

        while (numero == null) {
            System.out.print("Número da residência: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            try {
                ValidadorDadosUtil.validarNumeroResidencia(entrada);
                numero = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (numero == null) {
            break;}

        while (complemento == null) {
            System.out.print("Complemento: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            complemento = entrada;
        }

        if (complemento == null) {
            break;}

        while (bairro == null) {
            System.out.print("Nome do bairro: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            try {
                ValidadorDadosUtil.validarBairro(entrada);
                bairro = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (bairro == null) {
            break;}

        while (cidade == null) {
            System.out.print("Cidade: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            cidade = entrada;
        }

        if (cidade == null) {
            break;}

        while (estado == null) {
            System.out.print("Estado: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            try {
                ValidadorDadosUtil.validarEstado(entrada);
                estado = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (estado == null) {
            break;}

        while (cep == null) {
            System.out.print("Número do CEP: ");
            String entrada = sc.nextLine();
            if (entrada.trim().equalsIgnoreCase("sair"))
                break;
            try {
                ValidadorDadosUtil.validarCep(entrada);
                cep = entrada;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        if (cep == null) {
            break;}

        return new EnderecoFuncionario(logradouro, numero, complemento, bairro, cidade, estado, cep);
        }

        return null;
    }


    public TelefoneFuncionario lerTelefoneFuncionario() {
        String numeroTelefone = null;
        String matricula = null;

        while (true) { 

            while (numeroTelefone == null) {
                System.out.print("Número de telefone: ");
                String entrada = sc.next();
                if (entrada.trim().equalsIgnoreCase("sair"))
                    break;
                try {
                    validadorDadosUtil.validarTelefone(entrada);
                    numeroTelefone = entrada;
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }

            while (matricula == null) {
                System.out.print("Informe o número da matricula: ");
                String entrada = sc.next();
                if (entrada.trim().equalsIgnoreCase("sair"))
                    break;
                matricula = entrada;
                break;
            }

            if (matricula == null) {
                break;
            }

            return new TelefoneFuncionario(matricula, numeroTelefone);
            }

            return null;
        }

    
    public LocalDate lerData() {
        String data;
        while (true) {
            try {
                System.out.print("Digite a data no formato [dd/MM/yyyy]: ");
                data = sc.nextLine();
                validadorDadosUtil.validarData(data);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        DateTimeFormatter formatacaoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return LocalDate.parse(data, formatacaoData);
    }

    public String lerSenha() {
        String senha;
        while (true) { 
            System.out.print("Informe a senha: ");
            senha = sc.next();
            if (senha.equalsIgnoreCase("sair")) {
                return null;
            }
            if (validadorDadosUtil.validarSenha(senha) == true) {
                return senha;

            } else {
                System.out.println("A senhe deve ter letra maiúscula, minúscula e número");
            }
        }
    }
}