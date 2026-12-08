package musicas;

public class MusicaJaExisteException extends Exception {

    public MusicaJaExisteException() {
        super("A musica ja existe na colecao");
    }

    public MusicaJaExisteException(String s) {
        super(s);
    }
}
