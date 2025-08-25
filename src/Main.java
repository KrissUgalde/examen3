import Connection.ConexionDB;

public class Main {
    public static void main(String[] args) {
        // Probar conexión y autenticación
        boolean login = ConexionDB.autenticarUsuario("Merlina", "12345");
        System.out.println("¿Login exitoso? " + login);

        // Registrar nuevo usuario
        ConexionDB.registrarUsuario("Esmeralda", "pass123", "D:\\prg2\\exa2\\");

        // Registrar reproductor para Esmeralda
        ConexionDB.registrarReproductor("Esmeralda", "Streaming", "D:\\prg2\\exa2\\20250825\\XYZ123.dat");

        // Consultar reproductores de Merlina
        var lista = ConexionDB.obtenerReproductores("Merlina");
        System.out.println("Reproductores de Merlina:");
        lista.forEach(System.out::println);
    }
}