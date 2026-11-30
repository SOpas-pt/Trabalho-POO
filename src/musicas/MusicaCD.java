package musicas;

import java.time.LocalDate;

public class MusicaCD extends Musica {

    private String editora;

    public MusicaCD() {
        super();
        editora = "";
    }

    public MusicaCD(String titulo, String artista, String album, int duracao,
            LocalDate dataAquisicao, String localizacao, Categoria categoria, String editora) {
        super(titulo, artista, album, duracao, dataAquisicao, localizacao, categoria);
        this.editora = editora;
    }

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
        return super.toString() + " | Editora: " + editora;
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (super.equals(obj)) {
            MusicaCD m = (MusicaCD) obj;
            iguais = this.editora.equals(m.editora);
        }
        return iguais;
    }

    public MusicaCD clone() {
        MusicaCD copia = new MusicaCD(getTitulo(), getArtista(), getAlbum(), getDuracao(),
                getDataAquisicao(), getLocalizacao(), (Categoria) getCategoria().clone(), editora);
        copia.setId(getId());
        copia.setDesaparecida(isDesaparecida());
        return copia;
    }
}
