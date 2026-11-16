package conexao;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexaoBanco {

    public static Connection obterConexao() {
        try (InputStream acessoDB = abrirArquivoConfiguracao()) {
            if (acessoDB == null) {
                throw new FileNotFoundException("Arquivo de configuração database.properties não encontrado.");
            }

            Properties propriedasUsuario = new Properties();
            propriedasUsuario.load(acessoDB);

            String url = propriedasUsuario.getProperty("db.url");
            String usuario = propriedasUsuario.getProperty("db.user");
            String senha = propriedasUsuario.getProperty("db.password");

            if (url == null || url.isBlank() || usuario == null || usuario.isBlank()) {
                throw new SQLException("As propriedades db.url e db.user devem estar preenchidas no arquivo database.properties.");
            }

            return DriverManager.getConnection(url, usuario, senha);

        } catch (SQLException e) {
            System.out.println("Erro de banco de dados: " + e.getMessage());
            return null;
        } catch (IOException e) {
            System.out.println("Erro de arquivo: " + e.getMessage());
            return null;
        }
    }

    private static InputStream abrirArquivoConfiguracao() throws IOException {
        InputStream streamDoClassLoader = ConexaoBanco.class.getClassLoader()
                .getResourceAsStream("config/database.properties");
        if (streamDoClassLoader != null) {
            return streamDoClassLoader;
        }

        Path[] caminhosPossiveis = {
            Paths.get("src", "config", "database.properties"),
            Paths.get("config", "database.properties")
        };

        for (Path caminho : caminhosPossiveis) {
            if (Files.exists(caminho)) {
                return Files.newInputStream(caminho);
            }
        }

        return null;
    }
}
