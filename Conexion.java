import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/upn_inclusiva";
        String usuario = "root";
        String contrasena = "";

        try {
            Connection con = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("¡CONEXIÓN EXITOSA A LA BASE DE DATOS UPN_INCLUSIVA!");
            con.close();
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}

