/*
 * Trabalho Pratico de POO 2026/2027 - Tema: As minhas musicas
 * Grupo G06 
 *
 * Elementos do grupo:
 *   - Tomás Leal 53733
 *   - Gonçalo Simoes 52091
 *   - José Baltazar 53590 
 *   - Tomás Santos 54577 
 */

package musicas;

import java.time.LocalDate;

/**
 * Classe de teste das musicas (como a TesteEmp dos slides).
 * Executar: botao direito -> Run As -> Java Application.
 */
public class TesteMusica {

    public static void main(String[] args) {
        MusicaCD cd = new MusicaCD("Bohemian Rhapsody", "Queen", "A Night at the Opera", 355,
                "Rock", "Prateleira 2", LocalDate.of(2024, 5, 1), "EMI");
        MusicaDigital dig = new MusicaDigital("Blinding Lights", "The Weeknd", "After Hours", 200,
                "Pop", "Pasta Musica", LocalDate.now(), "mp3");
        MusicaCD m = new MusicaCD(); // construtor sem parametros

        System.out.println(cd);
        System.out.println(dig);
        System.out.println(m);
        System.out.println();

        // polimorfismo: cada objeto responde com o seu getFormato()
        Musica[] lista = new Musica[3];
        lista[0] = cd;
        lista[1] = dig;
        lista[2] = m;
        for (int i = 0; i < lista.length; i++) {
            System.out.println(lista[i].getFormato() + " -> " + lista[i].getDuracaoFormatada());
        }
        System.out.println();

        // clone e equals
        MusicaCD cd2 = (MusicaCD) cd.clone();
        System.out.println("clone igual ao original? " + cd.equals(cd2));
        System.out.println("clone e o mesmo objeto? " + (cd == cd2));
        cd2.setEditora("Outra");
        System.out.println("depois de mudar a editora do clone: " + cd.equals(cd2));
        System.out.println("original mantem a editora: " + cd.getEditora());
        System.out.println("CD igual a Digital? " + cd.equals(dig));
        System.out.println();

        // estado
        cd.setEmprestada(true);
        dig.setDesaparecida(true);
        System.out.println(cd);
        System.out.println(dig);
    }
}
