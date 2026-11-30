package musicas;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Persistencia: grava e le a Colecao inteira num ficheiro, com File e
 * ObjectStreams. Como a Colecao guarda tudo (musicas, pessoas, emprestimos),
 * as referencias entre objetos sao repostas na leitura.
 */
public class Ficheiros {

    public static final String NOME_FICHEIRO = "musicas.dat";

    public static void guardar(Colecao colecao) {
        File f = new File(NOME_FICHEIRO);
        try {
            FileOutputStream os = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(os);
            oos.writeObject(colecao);
            oos.flush();
            oos.close();
        } catch (IOException e) {
            System.out.println("Erro ao gravar o ficheiro: " + e.getMessage());
        }
    }

    // se o ficheiro nao existir (ou der erro) devolve uma colecao vazia
    public static Colecao carregar() {
        File f = new File(NOME_FICHEIRO);
        Colecao colecao = new Colecao();
        if (f.exists()) {
            try {
                FileInputStream is = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(is);
                colecao = (Colecao) ois.readObject();
                ois.close();
            } catch (IOException e) {
                System.out.println("Erro ao ler o ficheiro: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("Classe nao existente: " + e.getMessage());
            }
        }
        return colecao;
    }
}
