package musicas;

public class MusicaNaoExisteException extends Exception {

    public MusicaNaoExisteException() {
        super("A musica nao existe na colecao");
    }

    public MusicaNaoExisteException(String s) {
        super(s);
    }
}
