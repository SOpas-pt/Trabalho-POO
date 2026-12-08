package musicas;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Uma musica da colecao. Serializable para poder ser gravada em ficheiro
 * (ObjectOutputStream). As subclasses MusicaCD e MusicaDigital acrescentam
 * o que depende do formato.
 */
public class Musica implements Serializable {

    // variaveis de instancia
    private String titulo;
    private String artista;
    private String album;
    private int duracao; // em segundos
    private String categoria;
    private String localizacao; // onde esta guardada (prateleira, pasta, ...)
    private LocalDate dataAquisicao;
    private boolean emprestada;
    private boolean desaparecida;

    // construtores
    public Musica() {
        titulo = "";
        artista = "";
        album = "";
        duracao = 0;
        categoria = "";
        localizacao = "";
        dataAquisicao = LocalDate.now();
        emprestada = false;
        desaparecida = false;
    }

    public Musica(String titulo, String artista, String album, int duracao,
            String categoria, String localizacao, LocalDate dataAquisicao) {
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.duracao = duracao;
        this.categoria = categoria;
        this.localizacao = localizacao;
        this.dataAquisicao = dataAquisicao;
        this.emprestada = false;
        this.desaparecida = false;
    }

    // metodos de instancia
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }

    public boolean isEmprestada() {
        return emprestada;
    }

    public void setEmprestada(boolean emprestada) {
        this.emprestada = emprestada;
    }

    public boolean isDesaparecida() {
        return desaparecida;
    }

    public void setDesaparecida(boolean desaparecida) {
        this.desaparecida = desaparecida;
    }

    // formato da musica; as subclasses redefinem este metodo
    public String getFormato() {
        return "Musica";
    }

    // estado atual da musica (usado na interface grafica)
    public String getEstado() {
        String estado = "Disponivel";
        if (desaparecida) {
            estado = "Desaparecida";
        } else if (emprestada) {
            estado = "Emprestada";
        }
        return estado;
    }

    // duracao no formato mm:ss (ex.: 225 segundos -> 03:45)
    public String getDuracaoFormatada() {
        int min = duracao / 60;
        int seg = duracao % 60;
        String m = "" + min;
        String s = "" + seg;
        if (min < 10) {
            m = "0" + min;
        }
        if (seg < 10) {
            s = "0" + seg;
        }
        return m + ":" + s;
    }

    public String toString() {
        String s = "Titulo: " + titulo + " Artista: " + artista + " Album: " + album
                + " Duracao: " + getDuracaoFormatada() + " Categoria: " + categoria
                + " Localizacao: " + localizacao + " Adquirida em: " + dataAquisicao;
        if (emprestada) {
            s = s + " [EMPRESTADA]";
        }
        if (desaparecida) {
            s = s + " [DESAPARECIDA]";
        }
        return s;
    }

    // duas musicas sao a mesma se tiverem o mesmo titulo, artista e album
    public boolean equals(Object obj) {
        boolean iguais = false;
        if (obj != null && this.getClass() == obj.getClass()) {
            Musica m = (Musica) obj;
            iguais = this.titulo.equals(m.titulo) && this.artista.equals(m.artista)
                    && this.album.equals(m.album);
        }
        return iguais;
    }

    public Object clone() {
        Musica copia = new Musica(this.titulo, this.artista, this.album, this.duracao,
                this.categoria, this.localizacao, this.dataAquisicao);
        copia.emprestada = this.emprestada;
        copia.desaparecida = this.desaparecida;
        return copia;
    }
}
