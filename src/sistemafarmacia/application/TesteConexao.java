package sistemafarmacia.application;

import sistemafarmacia.connection.ConnectionFactory;

import java.sql.Connection;

public class TesteConexao {
    public static void main(String[] args) {

        Connection conn = ConnectionFactory.getConnection();
        System.out.println("Conectado com sucesso!");

    }
}
