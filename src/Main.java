import entities.Endereco;
import entities.PessoaFisica;
import entities.Telefone;
import menu.MenuCadastroCliente;
import menu.MenuPrincipal;
import repository.EnderecoRepository;
import repository.PessoaFisicaRepository;
import repository.TelefoneRepository;
import service.PessoaFisicaService;

import static util.LeitorDadosUtil.sc;

public class Main {
    public static void main(String[] args) {

        String opcaoMenuPrincipal = null;
        do {
            opcaoMenuPrincipal = MenuPrincipal.executar();
            if (opcaoMenuPrincipal.equals("1")) {
                String opcaoMenuCliente = MenuCadastroCliente.executar();
            }
        } while (!opcaoMenuPrincipal.equals("0"));

        System.out.println("opcao menu");
        opcaoMenuPrincipal = sc.nextLine();

        TelefoneRepository telefone = new TelefoneRepository();
        EnderecoRepository endereco = new EnderecoRepository();
        PessoaFisicaRepository pessoaFisicaRepository = new PessoaFisicaRepository(telefone,endereco);
        PessoaFisicaService pessoaFisicaService = new PessoaFisicaService(pessoaFisicaRepository);

        if (opcaoMenuPrincipal.equals("3")){
            System.out.println(pessoaFisicaService.buscarPorId(1));
        }
    }
}
