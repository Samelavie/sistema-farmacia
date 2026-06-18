package sistemafarmacia.connection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String url = "jdbc:mysql://localhost:3306/farmacia_db";
    private static final String usuario = "root";
    private static final String senha = "sa87088526";

    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(url, usuario, senha);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados. ", e);
        }

    }
}
