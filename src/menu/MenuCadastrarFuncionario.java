package menu;
import service.CargoService;
import service.FuncionarioService;
import util.LeitorDados;
import entities.Cargo;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import entities.TelefoneFuncionario;


public class MenuCadastrarFuncionario {
    public static void main(String[] args) {
        System.out.println("======================================================");
        System.out.println("                Cadastrando funcionário");
        System.out.println("======================================================");
        LeitorDados leitor = new LeitorDados();
        CargoService cs = new CargoService();
        MenuCargo mc = new MenuCargo();
        Funcionario funcionario = leitor.lerFuncionario();
        FuncionarioService fs = new FuncionarioService();
        EnderecoFuncionario enderFun = leitor.lerEnderecoFuncionario();
        TelefoneFuncionario TeleFun = leitor.lerTelefoneFuncionario();
        Cargo cargo = mc.menuSelecionarCargo(); 

        


        .cadastrarFuncionario(funcionario, enderFun, cargo);
}
}
