package factory;

import java.sql.Connection;
import java.sql.SQLException;
import gui.ClienteGUI;

public class TestaConexao {
    public static void main(String[] args) throws SQLException {
        Connection connection = new ConnectionFactory().getConnection();
        System.out.println("Conexão aberta");
        connection.close();

        // Inicializa e torna a tela visível
        ClienteGUI tela = new ClienteGUI();
        tela.setVisible(true);
    }
}
