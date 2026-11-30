package musicas;

public class EmprestimoNaoExisteException extends Exception {

    public EmprestimoNaoExisteException() {
        super("Nao existe emprestimo em curso para esta musica");
    }

    public EmprestimoNaoExisteException(String s) {
        super(s);
    }
}
