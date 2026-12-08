package myinputs;

import java.io.*;

/**
 * Classe Ler das aulas (FP2): leitura de dados do teclado.
 * Aqui so tem os metodos usados neste trabalho.
 */
public class Ler {
    // Metodo para ler uma String:
    public static String umaString() {
        String s = "";
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            s = in.readLine();
        } catch (IOException e) {
            System.out.println("Erro ao ler fluxo de entrada.");
        }
        return s;
    }

    // Metodo para ler um int:
    public static int umInt() {
        while (true) {
            try {
                return Integer.parseInt(umaString().trim());
            } catch (NumberFormatException e) {
                System.out.println("Nao e um inteiro valido!!!");
            }
        }
    }
}
