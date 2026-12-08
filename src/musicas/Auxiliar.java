package musicas;

import java.time.LocalDate;

/**
 * Metodos auxiliares estaticos (como os metodos static das aulas).
 * Usam so metodos de String e LocalDate dados nas aulas.
 */
public class Auxiliar {

    // passa as letras maiusculas (A-Z) a minusculas
    public static String minusculas(String texto) {
        String resultado = "";
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + 32);
            }
            resultado = resultado + c;
        }
        return resultado;
    }

    // compara dois textos sem distinguir maiusculas de minusculas
    public static boolean iguaisSemMaiusculas(String a, String b) {
        return minusculas(a).equals(minusculas(b));
    }

    // true se o texto contem o pedaco (usa indexOf); sem distinguir maiusculas
    public static boolean contem(String texto, String pedaco) {
        return minusculas(texto).indexOf(minusculas(pedaco)) >= 0;
    }

    // true se a data a e anterior a data b
    // (uma data escreve-se aaaa-mm-dd, por isso comparar os textos da a mesma ordem)
    public static boolean antes(LocalDate a, LocalDate b) {
        return a.toString().compareTo(b.toString()) < 0;
    }
}
