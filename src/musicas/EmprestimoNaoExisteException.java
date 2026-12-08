package musicas;

public class EmprestimoNaoExisteException extends Exception {

    public EmprestimoNaoExisteException() {
        super("Nao existe nenhum emprestimo em curso desta musica");
    }

    public EmprestimoNaoExisteException(String s) {
        super(s);
    }
}
