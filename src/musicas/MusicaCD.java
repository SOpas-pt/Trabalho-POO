package musicas;

import java.time.LocalDate;

/**
 * Musica em CD. Alem do que herda de Musica, tem a editora.
 */
public class MusicaCD extends Musica {

    private String editora;

    // construtores
    public MusicaCD() {
        super();
        editora = "";
    }

    public MusicaCD(String titulo, String artista, String album, int duracao,
            String categoria, String localizacao, LocalDate dataAquisicao, String editora) {
        super(titulo, artista, album, duracao, categoria, localizacao, dataAquisicao);
        this.editora = editora;
    }

    // metodos de instancia
    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getFormato() {
        return "CD";
    }

    public String toString() {
        return super.toString() + " Editora: " + editora;
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (super.equals(obj)) {
            MusicaCD m = (MusicaCD) obj;
            iguais = this.editora.equals(m.editora);
        }
        return iguais;
    }

    public Object clone() {
        MusicaCD copia = new MusicaCD(getTitulo(), getArtista(), getAlbum(), getDuracao(),
                getCategoria(), getLocalizacao(), getDataAquisicao(), this.editora);
        copia.setEmprestada(isEmprestada());
        copia.setDesaparecida(isDesaparecida());
        return copia;
    }
}
