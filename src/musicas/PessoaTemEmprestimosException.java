package musicas;

public class PessoaTemEmprestimosException extends Exception {

    public PessoaTemEmprestimosException() {
        super("Este amigo ainda tem musicas emprestadas");
    }

    public PessoaTemEmprestimosException(String s) {
        super(s);
    }
}
