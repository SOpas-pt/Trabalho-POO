package musicas;

public class MusicaJaEmprestadaException extends Exception {

    public MusicaJaEmprestadaException() {
        super("A musica ja esta emprestada");
    }

    public MusicaJaEmprestadaException(String s) {
        super(s);
    }
}
