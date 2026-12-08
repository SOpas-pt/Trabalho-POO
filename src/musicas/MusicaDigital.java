package musicas;

import java.time.LocalDate;

/**
 * Musica digital (ficheiro no computador). Alem do que herda de Musica, tem
 * o formato do ficheiro (mp3, flac, ...).
 */
public class MusicaDigital extends Musica {

    private String formatoFicheiro;

    // construtores
    public MusicaDigital() {
        super();
        formatoFicheiro = "";
    }

    public MusicaDigital(String titulo, String artista, String album, int duracao,
            String categoria, String localizacao, LocalDate dataAquisicao, String formatoFicheiro) {
        super(titulo, artista, album, duracao, categoria, localizacao, dataAquisicao);
        this.formatoFicheiro = formatoFicheiro;
    }

    // metodos de instancia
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
        return super.toString() + " Ficheiro: " + formatoFicheiro;
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (super.equals(obj)) {
            MusicaDigital m = (MusicaDigital) obj;
            iguais = this.formatoFicheiro.equals(m.formatoFicheiro);
        }
        return iguais;
    }

    public Object clone() {
        MusicaDigital copia = new MusicaDigital(getTitulo(), getArtista(), getAlbum(), getDuracao(),
                getCategoria(), getLocalizacao(), getDataAquisicao(), this.formatoFicheiro);
        copia.setEmprestada(isEmprestada());
        copia.setDesaparecida(isDesaparecida());
        return copia;
    }
}
