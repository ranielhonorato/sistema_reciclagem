package menu;
import conexao.ConexaoBanco;
import entities.Cargo;
import entities.EnderecoFuncionario;
import entities.Funcionario;
import entities.TelefoneFuncionario;
import java.sql.Connection;
import java.sql.SQLException;
import service.CargoService;
import service.EnderecoFuncionarioService;
import service.FuncionarioService;
import service.TelefoneFuncionarioService;


public class MenuFuncionario {
    public static void main(String[] args) throws SQLException {
        Connection conn = ConexaoBanco.obterConexao();
        if (conn == null) {
            throw new SQLException("Não foi possível abrir a conexão com o banco de dados.");
        }
        conn.setAutoCommit(false);
        
        CargoService cs = new CargoService();
        FuncionarioService fs = new FuncionarioService();
        EnderecoFuncionarioService es = new EnderecoFuncionarioService();
        TelefoneFuncionarioService tf = new TelefoneFuncionarioService();
        MenuCargo mc = new MenuCargo();

        while (true) {
            System.out.println("======================================================");
            System.out.println("                Cadastrando funcionário");
            System.out.println("======================================================");

            
            //LeitorDadosUtil leitor = new LeitorDadosUtil();
            /*
            Funcionario funcionario = leitor.lerFuncionario();
            if (funcionario == null) {break;}
            
            EnderecoFuncionario enderFun = leitor.lerEnderecoFuncionario();
            if (enderFun == null) {break;}
            
            TelefoneFuncionario teleFun = leitor.lerTelefoneFuncionario();
            if (teleFun == null) {break;}

            Cargo cargo = mc.menuSelecionarCargo();
            if (cargo == null) {
                break;
            }
            */
           EnderecoFuncionario enderFun = new EnderecoFuncionario("Sair", "Sair", "Sair", "Sair", "Sair", "Sair", "Sair");
           Funcionario funcionario = new Funcionario("Vinicius da Silva Tavares", "11808835433", "1451451111");
           TelefoneFuncionario teleFun = new TelefoneFuncionario("1451451111", "8798852088");
           Cargo cargo = cs.getCargoPorID(1);
   

            try {
                es.cadastrarEnderecoFuncionario(conn, enderFun);
                fs.cadastrarFuncionario(conn, funcionario, enderFun, cargo);
                tf.cadastrar(conn, teleFun);

                conn.commit();
                System.out.print("Funcionario cadastrado com sucesso.");
                break;

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}