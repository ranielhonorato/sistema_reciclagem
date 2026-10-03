package conexao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import com.sun.tools.javac.Main;


public class ConexaoBanco {

    public static Connection obterConexao() {
        try (InputStream acessoDB = Main.class.getClassLoader().getResourceAsStream("config/database.properties")) {

            Properties propriedasUsuario = new Properties();
            propriedasUsuario.load(acessoDB);

            String url = propriedasUsuario.getProperty("db.url");
            String usario = propriedasUsuario.getProperty("db.user");
            String senha = propriedasUsuario.getProperty("db.password");

            return DriverManager.getConnection(url, usario, senha);


        } catch (SQLException e) {
            System.out.println("Erro de arquivo: " + e.getMessage());
            return null;
        } catch (IOException e) {
            System.out.println("Erro de banco de dados:: " + e.getMessage());
            return null;
        }
    }
}
