package musicas;

public class MusicaDesaparecidaException extends Exception {

    public MusicaDesaparecidaException() {
        super("A musica esta registada como desaparecida");
    }

    public MusicaDesaparecidaException(String s) {
        super(s);
    }
}
