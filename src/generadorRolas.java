public class GeneradorRolas {
        private static final String[] artistas = {"Shakira", "Coldplay", "Adele", "Bad Bunny"};
        private static final String[] discos = {"Hits Vol.1", "Best Of", "Live Tour", "Album 2025"};
        private static final String[] nombres = {"Canción A", "Canción B", "Canción C", "Canción D"};

        public static Rola generarRola() {
            Random rand = new Random();
            String artista = artistas[rand.nextInt(artistas.length)];
            String disco = discos[rand.nextInt(discos.length)];
            String nombre = nombres[rand.nextInt(nombres.length)];
            double duracion = 2 + rand.nextDouble() * 4; // entre 2 y 6 min
            return new Rola(artista, disco, nombre, duracion);
        }
    }

}
