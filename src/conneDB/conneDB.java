package conneDB;
public class ConneDB {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=Examen;encrypt=true;trustServerCertificate=true";
    private static final String USUARIO = "sa";   // tu usuario de SQL Server
    private static final String CONTRASENA = "tuPassword"; // tu contraseña

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("✅ Conexión exitosa a SQL Server");
            return con;
        } catch (Exception e) {
            System.out.println("❌ Error en la conexión: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        getConnection(); // para probar que funciona
    }
}




















