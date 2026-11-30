package musicas;

import java.time.LocalDate;

public class MusicaDigital extends Musica {

    private String formatoFicheiro; // mp3, flac, wav, ...

    public MusicaDigital() {
        super();
        formatoFicheiro = "";
    }

    public MusicaDigital(String titulo, String artista, String album, int duracao,
            LocalDate dataAquisicao, String localizacao, Categoria categoria, String formatoFicheiro) {
        super(titulo, artista, album, duracao, dataAquisicao, localizacao, categoria);
        this.formatoFicheiro = formatoFicheiro;
    }

    public String getFormatoFicheiro() {
        return formatoFicheiro;
    }

    public void setFormatoFicheiro(String formatoFicheiro) {
        this.formatoFicheiro = formatoFicheiro;
    }

    public String getFormato() {
        return "Digital";
    }

    public String toString() {
        return super.toString() + " | Ficheiro: " + formatoFicheiro;
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (super.equals(obj)) {
            MusicaDigital m = (MusicaDigital) obj;
            iguais = this.formatoFicheiro.equals(m.formatoFicheiro);
        }
        return iguais;
    }

    public MusicaDigital clone() {
        MusicaDigital copia = new MusicaDigital(getTitulo(), getArtista(), getAlbum(), getDuracao(),
                getDataAquisicao(), getLocalizacao(), (Categoria) getCategoria().clone(), formatoFicheiro);
        copia.setId(getId());
        copia.setDesaparecida(isDesaparecida());
        return copia;
    }
}
