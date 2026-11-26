import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TramiteDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/upn_inclusiva";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // CREATE
    public void insertarTramite(String nombre, String descripcion, String categoria) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO tramites (nombre, descripcion, categoria) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, nombre);
            pst.setString(2, descripcion);
            pst.setString(3, categoria);
            pst.executeUpdate();
            System.out.println("✅ Trámite insertado: " + nombre);
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    // READ
    public void listarTramites() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "SELECT * FROM tramites";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            System.out.println("--- LISTA DE TRÁMITES ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Nombre: " + rs.getString("nombre") + 
                                   " | Categoría: " + rs.getString("categoria"));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }

    // UPDATE
    public void actualizarTramite(int id, String nuevoNombre) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "UPDATE tramites SET nombre = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, nuevoNombre);
            pst.setInt(2, id);
            pst.executeUpdate();
            System.out.println("🔄 Trámite actualizado con ID: " + id);
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarTramite(int id) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "DELETE FROM tramites WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("🗑️ Trámite eliminado con ID: " + id);
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}