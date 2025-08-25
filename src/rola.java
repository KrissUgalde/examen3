import java.io.Serializable;

public class rola implements Serializable {
    private String artista;
    private String disco;
    private String nombre;
    private double duracion; // en minutos

    public rola(String artista, String disco, String nombre, double duracion) {
        this.artista = artista;
        this.disco = disco;
        this.nombre = nombre;
        this.duracion = duracion;
    }

    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }

    public String getDisco() { return disco; }
    public void setDisco(String disco) { this.disco = disco; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getDuracion() { return duracion; }
    public void setDuracion(double duracion) { this.duracion = duracion; }

    @Override
    public String toString() {
        return "Rola{" +
                "artista='" + artista + '\'' +
                ", disco='" + disco + '\'' +
                ", nombre='" + nombre + '\'' +
                ", duracion=" + duracion +
                '}';
    }
}

