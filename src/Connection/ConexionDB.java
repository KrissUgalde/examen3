package Connection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConexionDB {

    // Cambia estos valores según tu instalación de SQL Server
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=ReproductoresDB;encrypt=false";
    private static final String USER = "sa";         // Aqui colocas tu usuario de SQL Server
    private static final String PASSWORD = "Admin1234!";  // Aqui va tu contraseña de SQL Server

    // 1. Obtener la conexión
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 2. Autenticación del usuario
    public static boolean autenticarUsuario(String nombre, String contrasena) {
        String sql = "SELECT * FROM Usuarios WHERE NombreUsuario=? AND Contrasena=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, contrasena);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true si encontró usuario
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. Registrar nuevo usuario
    public static void registrarUsuario(String nombre, String contrasena, String carpetaBase) {
        String sql = "INSERT INTO Usuarios (NombreUsuario, Contrasena, CarpetaBase) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, contrasena);
            stmt.setString(3, carpetaBase);

            stmt.executeUpdate();
            System.out.println("Usuario registrado con éxito: " + nombre);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Registrar reproductor musical
    public static void registrarReproductor(String nombreUsuario, String tipo, String rutaArchivo) {
        String sql = "INSERT INTO Reproductores (UsuarioID, TipoReproductor, RutaArchivo) " +
                "VALUES ((SELECT UsuarioID FROM Usuarios WHERE NombreUsuario=?), ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombreUsuario);
            stmt.setString(2, tipo);
            stmt.setString(3, rutaArchivo);

            stmt.executeUpdate();
            System.out.println("Reproductor registrado con éxito para usuario: " + nombreUsuario);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. Recuperar la lista de los reproductores de un usuario
    public static List<String> obtenerReproductores(String nombreUsuario) {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT TipoReproductor, RutaArchivo, FechaCreacion " +
                "FROM Reproductores r " +
                "JOIN Usuarios u ON r.UsuarioID = u.UsuarioID " +
                "WHERE u.NombreUsuario=?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombreUsuario);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String tipo = rs.getString("TipoReproductor");
                String ruta = rs.getString("RutaArchivo");
                String fecha = rs.getString("FechaCreacion");

                lista.add(tipo + " | " + ruta + " | " + fecha);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
