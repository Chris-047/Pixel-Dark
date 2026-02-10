package connectMySql;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;


public class ConnectFactory {
    
    public Connection getConnection() {
        
        try {
           
            return DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/pixel_dark",
                "root",
                "utra3400"
            );

        } catch (Exception e) {
           
            JOptionPane.showMessageDialog(
                null,
                "Erro de conexão:\n" + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
            return null;
        }
    }
}
