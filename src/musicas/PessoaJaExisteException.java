package musicas;

public class PessoaJaExisteException extends Exception {

    public PessoaJaExisteException() {
        super("Ja existe um amigo com esse nome");
    }

    public PessoaJaExisteException(String s) {
        super(s);
    }
}
