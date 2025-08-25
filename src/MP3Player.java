public class MP3Player extends ReproductorMusical {
        private String marca;

        public MP3Player(String marca) {
            super("MP3 Player");
            this.marca = marca;
        }

        @Override
        public void imprimirDatos() {
            System.out.println("Reproductor: " + tipo + " | Marca: " + marca);
            playlist.forEach(System.out::println);
        }
    }

    public class CDPlayer extends ReproductorMusical {
        private int capacidadCD; // en MB

        public CDPlayer(int capacidadCD) {
            super("CD Player");
            this.capacidadCD = capacidadCD;
        }

        @Override
        public void imprimirDatos() {
            System.out.println("Reproductor: " + tipo + " | Capacidad: " + capacidadCD + "MB");
            playlist.forEach(System.out::println);
        }
    }

    public class StreamingPlayer extends ReproductorMusical {
        private String plataforma;

        public StreamingPlayer(String plataforma) {
            super("Streaming Player");
            this.plataforma = plataforma;
        }

        @Override
        public void imprimirDatos() {
            System.out.println("Reproductor: " + tipo + " | Plataforma: " + plataforma);
            playlist.forEach(System.out::println);
        }
    }

}
