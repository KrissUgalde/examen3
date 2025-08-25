import java.sql.Connection;
import java.sql.PreparedStatement;

public class reproductorMusical {
    public static void registrarReproductor(int idUsuario, String tipoReproductor, String rutaArchivo) {
        String sql = "INSERT INTO Reproductores (idUsuario, tipoReproductor, rutaArchivo) VALUES (?, ?, ?)";

        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setString(2, tipoReproductor);
            ps.setString(3, rutaArchivo);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Reproductor registrado correctamente en la BD.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

