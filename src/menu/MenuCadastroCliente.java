package menu;

import entities.Endereco;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import entities.Telefone;
import repository.EnderecoRepository;
import repository.PessoaFisicaRepository;
import repository.PessoaJuridicaRepository;
import repository.TelefoneRepository;
import service.EnderecoService;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;
import util.LeitorDadosUtil;
import util.ValidadorClienteUtil;

import java.time.LocalDate;

import static util.LeitorDadosUtil.sc;

public class MenuCadastroCliente {

    public static String executar() {
        TelefoneRepository telefoneRepository = new TelefoneRepository();
        EnderecoRepository enderecoRepository = new EnderecoRepository();
        PessoaFisicaRepository pessoaFisicaRepository = new PessoaFisicaRepository(telefoneRepository, enderecoRepository);
        PessoaJuridicaRepository pessoaJuridicaRepository = new PessoaJuridicaRepository(telefoneRepository, enderecoRepository);
        PessoaFisicaService pessoaFisicaService = new PessoaFisicaService(pessoaFisicaRepository);
        PessoaJuridicaService pessoaJuridicaService = new PessoaJuridicaService(pessoaJuridicaRepository);
        EnderecoService enderecoService = new EnderecoService();
        ValidadorClienteUtil validadorClienteUtil = new ValidadorClienteUtil();
        LeitorDadosUtil leitorDadosUtil = new LeitorDadosUtil(pessoaFisicaService, pessoaJuridicaService, enderecoService, validadorClienteUtil);

        Endereco endereco = null;
        Telefone telefone = null;
        String cpf = null;
        String cnpj = null;
        LocalDate dataNascimento = null;

        String tipoCliente;
        do {
            System.out.println("\n========== CADASTRO DE CLIENTE ==========");
            System.out.println("Escolha o tipo do cliente:");
            System.out.println("1 - Pessoa física");
            System.out.println("2 - Pessoa jurídica");
            System.out.println("0 - voltar");
            tipoCliente = sc.nextLine();

            if (!tipoCliente.equals("1") && !tipoCliente.equals("2") && !tipoCliente.equals("0")) {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (!tipoCliente.equals("1") && !tipoCliente.equals("2") && !tipoCliente.equals("0"));

        if (tipoCliente.equals("0")) {
            return tipoCliente;
        }

        System.out.println("\n========== INICIANDO CADASTRO DO CLIENTE ==========");
        String nome = leitorDadosUtil.lerNome();
        telefone = leitorDadosUtil.lerTelefone();
        String email = leitorDadosUtil.lerEmail();

        if (tipoCliente.equals("1")) {
            dataNascimento = leitorDadosUtil.lerData();
            cpf = leitorDadosUtil.lerCpf();
        } else {
            cnpj = leitorDadosUtil.lerCnpj();
        }

        System.out.println("\n========== CADASTRO ENDEREÇO DO CLIENTE ==========");
        endereco = leitorDadosUtil.lerEndereco();

        if (tipoCliente.equals("1")) {
            PessoaFisica pessoaFisica = new PessoaFisica(nome, dataNascimento, cpf, telefone, email, endereco);
            pessoaFisicaService.salvarPessoaFisica(pessoaFisica);
        } else {
            PessoaJuridica pessoaJuridica = new PessoaJuridica(nome, cnpj, telefone, email, endereco);
            pessoaJuridicaService.salvarPessoaJuridica(pessoaJuridica);
        }

        return tipoCliente;
    }
}

