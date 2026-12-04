package mx.itson.torneospadel.modelos;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Conexion{
    
    private static Conexion instancia;
    
    private final String usuario ="root";
    private final String clave = "admin";
    private final String url ="jdbc:mysql://localhost:3306/torneosPadel?useSSL=false&serverTimezone=UTC";
    
    private Connection con;

    // Constructor privado para evitar usar: new Conexion()
    private Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url,usuario,clave);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Conexion.class.getName())
                    .log(Level.SEVERE, null, ex);
        }
    }

    // Obtiene la única instancia del sistema
    public static Conexion getInstance() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    public Connection getConnection() {
        return con;
    }
    
    public PreparedStatement prepareStatement(String sql)
            throws SQLException {

        return con.prepareStatement(sql);

    }
}