package musicas;

public class DataInvalidaException extends Exception {

    public DataInvalidaException() {
        super("Data invalida");
    }

    public DataInvalidaException(String s) {
        super(s);
    }
}
