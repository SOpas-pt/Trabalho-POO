package musicas;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Persistencia: grava e le a Colecao inteira num ficheiro, com File e ObjectStreams.
 */
public class Ficheiros {

    public static final String NOME_FICHEIRO = "musicas.dat";

    public static void guardar(Colecao colecao) throws IOException {
        File f = new File(NOME_FICHEIRO);
        FileOutputStream os = new FileOutputStream(f);
        ObjectOutputStream oos = new ObjectOutputStream(os);
        oos.writeObject(colecao);
        oos.flush();
        oos.close();
    }

    // se o ficheiro ainda nao existir devolve uma colecao vazia
    public static Colecao carregar() throws IOException, ClassNotFoundException {
        Colecao colecao = new Colecao();
        File f = new File(NOME_FICHEIRO);
        if (f.exists()) {
            FileInputStream is = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(is);
            colecao = (Colecao) ois.readObject();
            ois.close();
        }
        return colecao;
    }
}
