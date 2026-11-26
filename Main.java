public class Main {
    public static void main(String[] args) {
        TramiteDAO dao = new TramiteDAO();
        
        // 1. Insertar
        dao.insertarTramite("Cancelación parcial", "Salirse de una materia en semanas 5-8", "Vida Académica");
        dao.insertarTramite("Reclamo de nota", "Reclamar una calificación injusta", "Vida Académica");
        
        // 2. Listar
        dao.listarTramites();
        
        // 3. Actualizar (suponiendo que el ID 1 existe)
        dao.actualizarTramite(1, "Cancelación de materia (Actualizado)");
        
        // 4. Eliminar (suponiendo que el ID 2 existe)
        dao.eliminarTramite(2);
    }
}