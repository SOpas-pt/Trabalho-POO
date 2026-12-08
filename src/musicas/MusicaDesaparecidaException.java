package musicas;

public class MusicaDesaparecidaException extends Exception {

    public MusicaDesaparecidaException() {
        super("A musica esta desaparecida");
    }

    public MusicaDesaparecidaException(String s) {
        super(s);
    }
}
