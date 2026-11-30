package musicas;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Superclasse abstrata de todas as musicas da colecao.
 * As subclasses (MusicaCD, MusicaVinil, MusicaDigital) acrescentam o que
 * depende do formato.
 */
public abstract class Musica implements Serializable {

    private int id; // atribuido pela Colecao quando a musica e adicionada
    private String titulo;
    private String artista;
    private String album;
    private int duracao; // em segundos
    private LocalDate dataAquisicao;
    private String localizacao; // onde esta guardada: prateleira, pasta, ...
    private Categoria categoria;
    private boolean desaparecida;

    public Musica() {
        id = 0;
        titulo = "";
        artista = "";
        album = "";
        duracao = 0;
        dataAquisicao = LocalDate.now();
        localizacao = "";
        categoria = new Categoria();
        desaparecida = false;
    }

    public Musica(String titulo, String artista, String album, int duracao,
            LocalDate dataAquisicao, String localizacao, Categoria categoria) {
        this.id = 0;
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.duracao = duracao;
        this.dataAquisicao = dataAquisicao;
        this.localizacao = localizacao;
        this.categoria = categoria;
        this.desaparecida = false;
    }

    // metodo que cada subclasse tem de implementar
    public abstract String getFormato();

    public abstract Musica clone();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public boolean isDesaparecida() {
        return desaparecida;
    }

    public void setDesaparecida(boolean desaparecida) {
        this.desaparecida = desaparecida;
    }

    // duracao no formato mm:ss
    public String getDuracaoFormatada() {
        int min = duracao / 60;
        int seg = duracao % 60;
        String s = "" + seg;
        if (seg < 10) {
            s = "0" + seg;
        }
        return min + ":" + s;
    }

    public String toString() {
        String s = "[" + id + "] " + titulo + " - " + artista + " (" + album + ") "
                + getDuracaoFormatada() + " | " + getFormato() + " | " + categoria
                + " | Adquirida em " + dataAquisicao + " | Local: " + localizacao;
        if (desaparecida) {
            s = s + " | DESAPARECIDA";
        }
        return s;
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (obj != null && this.getClass() == obj.getClass()) {
            Musica m = (Musica) obj;
            iguais = this.id == m.id && this.titulo.equals(m.titulo)
                    && this.artista.equals(m.artista) && this.album.equals(m.album)
                    && this.duracao == m.duracao
                    && this.dataAquisicao.equals(m.dataAquisicao)
                    && this.localizacao.equals(m.localizacao)
                    && this.categoria.equals(m.categoria)
                    && this.desaparecida == m.desaparecida;
        }
        return iguais;
    }
}
