package menu;

import entities.Endereco;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import entities.Telefone;
import java.time.LocalDate;
import repository.EnderecoRepository;
import repository.PessoaFisicaRepository;
import repository.PessoaJuridicaRepository;
import repository.TelefoneRepository;
import service.EnderecoService;
import service.PessoaFisicaService;
import service.PessoaJuridicaService;
import util.LeitorDadosUtil;
import util.ValidadorDadosUtil;

import java.time.LocalDate;

import static util.LeitorDadosUtil.sc;


public class MenuCliente {

    public static Integer executar() {
        TelefoneRepository telefoneRepository = new TelefoneRepository();
        EnderecoRepository enderecoRepository = new EnderecoRepository();
        PessoaFisicaRepository pessoaFisicaRepository = new PessoaFisicaRepository(telefoneRepository,
                enderecoRepository);
        PessoaJuridicaRepository pessoaJuridicaRepository = new PessoaJuridicaRepository(telefoneRepository,
                enderecoRepository);
        PessoaFisicaService pessoaFisicaService = new PessoaFisicaService(pessoaFisicaRepository);
        PessoaJuridicaService pessoaJuridicaService = new PessoaJuridicaService(pessoaJuridicaRepository);
        EnderecoService enderecoService = new EnderecoService();
        ValidadorDadosUtil validadorClienteUtil = new ValidadorDadosUtil();
        LeitorDadosUtil leitorDadosUtil = new LeitorDadosUtil(pessoaFisicaService, pessoaJuridicaService,
                enderecoService, validadorClienteUtil);


        Endereco endereco = null;
        Telefone telefone = null;
        String cpf = null;
        String cnpj = null;
        LocalDate dataNascimento = null;

        int escolhaMenu;
        int totalOpcoes = 5;
        do {
            System.out.println("\n========== MENU CLIENTE ==========");
            System.out.println("1 - Cadastrar cliente pessoa física");
            System.out.println("2 - Cadastrar cliente pessoa jurídica");
            System.out.println("3 - Buscar cliente por ID");
            System.out.println("4 - Listar todos os clientes");
            System.out.println("5 - Deletar cliente");
            System.out.println("0 - voltar");
            escolhaMenu = sc.nextInt();
            sc.nextLine();

            if (escolhaMenu > 5) {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (escolhaMenu < 1 || escolhaMenu > totalOpcoes);

        if (escolhaMenu == 0) {
            return escolhaMenu;
        }

        if (escolhaMenu == 1 || escolhaMenu == 2) {
            System.out.println("\n========== INICIANDO CADASTRO DO CLIENTE ==========");
            String nome = leitorDadosUtil.lerNome();
            telefone = leitorDadosUtil.lerTelefone();
            String email = leitorDadosUtil.lerEmail();

            if (escolhaMenu == 1) {
                dataNascimento = leitorDadosUtil.lerData();
                cpf = leitorDadosUtil.lerCpf();
            } else {
                cnpj = leitorDadosUtil.lerCnpj();
            }

            System.out.println("\n========== CADASTRO ENDEREÇO DO CLIENTE ==========");
            endereco = leitorDadosUtil.lerEndereco();

            if (escolhaMenu == 1) {
                PessoaFisica pessoaFisica = new PessoaFisica(nome, dataNascimento, cpf, telefone, email, endereco);
                pessoaFisicaService.salvar(pessoaFisica);
            } else {
                PessoaJuridica pessoaJuridica = new PessoaJuridica(nome, cnpj, telefone, email, endereco);
                pessoaJuridicaService.salvarPessoaJuridica(pessoaJuridica);
            }
        }

        if (escolhaMenu == 3) {
            System.out.println("Digite o ID do cliente que esta procurando: ");
            Integer idProcurado = Integer.parseInt(sc.nextLine());

            PessoaFisica pf = pessoaFisicaService.buscarPorId(idProcurado);
            PessoaJuridica pj = pessoaJuridicaService.buscarPorId(idProcurado);

            if (pf != null) {
                System.out.println(pf);
            } else if (pj != null) {
                System.out.println(pj);
            } else {
                System.out.println("Cliente com ID " + idProcurado + " não encontrado!");
            }
        }

        if (escolhaMenu == 4) {
            if (!pessoaFisicaService.listar().isEmpty() || !pessoaJuridicaRepository.listar().isEmpty()) {
                System.out.println("Clientes: ");
                pessoaFisicaService.listar().forEach(System.out::println);
            } else {
                System.out.println("Não existem clientes cadastrados no banco de dados.");
            }
        }

        if (escolhaMenu == 5) {
            System.out.println("Digite o ID do cliente que deseja deletar");
            int deletarId = Integer.parseInt(sc.nextLine());
            if(pessoaFisicaService.deletarPorId(deletarId) == true || pessoaJuridicaService.deletarPorId(deletarId) == true){
                pessoaFisicaService.deletarPorId(deletarId);
                pessoaJuridicaService.deletarPorId(deletarId);
            } else {
                System.out.println("ID: " + deletarId + " não encontrado!");
            }
        }

        return escolhaMenu;
    }
}
