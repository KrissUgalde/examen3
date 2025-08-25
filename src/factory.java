import conneDB.String;

public class factory {
        public static ReproductorMusical crearReproductor(String tipo) {
            switch (tipo.toLowerCase()) {
                case "mp3": return new MP3Player("Sony");
                case "cd": return new CDPlayer(700);
                case "streaming": return new StreamingPlayer("Spotify");
                default: throw new IllegalArgumentException("Tipo no válido");
            }
        }
    }

}
