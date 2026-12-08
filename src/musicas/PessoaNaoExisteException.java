package musicas;

public class PessoaNaoExisteException extends Exception {

    public PessoaNaoExisteException() {
        super("O amigo nao existe na lista");
    }

    public PessoaNaoExisteException(String s) {
        super(s);
    }
}
