package conexao;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import util.LeitorDadosUtil;

public class ConexaoBanco {
    private static final String ARQUIVO = "src/config/database.properties";

    public static Connection obterConexao() {
        Properties propriedades = lerConfiguracoes();
        String url = propriedades.getProperty("db.url");
        String usuario = propriedades.getProperty("db.user");
        String senha = propriedades.getProperty("db.password");

        try {
            return DriverManager.getConnection(url, usuario, senha);
        } catch (SQLException erro) {
            System.out.println("Erro ao conectar ao banco: " + erro.getMessage());
            return null;
        }
    }

    public static void inicializarConfiguracao() {
        Properties propriedades = lerConfiguracoes();
        String url = propriedades.getProperty("db.url");

        if (url == null || url.isBlank()) {
            System.out.print("URL JDBC do banco de dados: ");
            url = LeitorDadosUtil.sc.nextLine().trim();
            if (url.isBlank()) {
                throw new IllegalStateException("A URL JDBC do banco é obrigatória.");
            }
            propriedades.setProperty("db.url", url);
        }

        String usuario = propriedades.getProperty("db.user");
        String senha = propriedades.getProperty("db.password");

        if (usuario != null && !usuario.isBlank() && senha != null && !senha.isBlank()) {
            try {
                testarConexao(url, usuario, senha);
                salvarConfiguracoes(propriedades);
                return;
            } catch (SQLException erro) {
                System.out.println("As credenciais salvas não funcionaram. Informe novamente.");
            }
        }

        while (true) {
            System.out.print("Usuário do banco de dados: ");
            usuario = LeitorDadosUtil.sc.nextLine().trim();
            if (usuario.isBlank()) {
                System.out.println("O usuário do banco é obrigatório.");
                continue;
            }

            System.out.print("Senha do banco de dados: ");
            senha = LeitorDadosUtil.sc.nextLine();
            if (senha.isBlank()) {
                System.out.println("A senha do banco é obrigatória.");
                continue;
            }

            try {
                testarConexao(url, usuario, senha);
                propriedades.setProperty("db.user", usuario);
                propriedades.setProperty("db.password", senha);
                salvarConfiguracoes(propriedades);
                System.out.println("Configurações salvas com sucesso.");
                return;
            } catch (SQLException erro) {
                System.out.println("Não foi possível conectar. Verifique os dados e tente novamente.");
            }
        }
    }

    private static Properties lerConfiguracoes() {
        Properties propriedades = new Properties();

        try (FileInputStream arquivo = new FileInputStream(ARQUIVO)) {
            propriedades.load(arquivo);
        } catch (FileNotFoundException erro) {
            System.out.println("Arquivo de configuração ainda não existe. Será criado após conectar.");
        } catch (IOException erro) {
            throw new RuntimeException("Erro ao ler o arquivo de configuração: " + erro.getMessage());
        }

        return propriedades;
    }

    private static void salvarConfiguracoes(Properties propriedades) {
        try (FileOutputStream arquivo = new FileOutputStream(ARQUIVO)) {
            propriedades.store(arquivo, "Configuração do banco de dados");
        } catch (IOException erro) {
            throw new RuntimeException("Erro ao salvar o arquivo de configuração: " + erro.getMessage());
        }
    }

    private static void testarConexao(String url, String usuario, String senha) throws SQLException {
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) {
            System.out.println("Conexão com o banco realizada com sucesso.");
        }
    }
}
