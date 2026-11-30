package musicas;

import java.time.LocalDate;

public class MusicaVinil extends Musica {

    private int rpm; // 33 ou 45, por exemplo

    public MusicaVinil() {
        super();
        rpm = 33;
    }

    public MusicaVinil(String titulo, String artista, String album, int duracao,
            LocalDate dataAquisicao, String localizacao, Categoria categoria, int rpm) {
        super(titulo, artista, album, duracao, dataAquisicao, localizacao, categoria);
        this.rpm = rpm;
    }

    public int getRpm() {
        return rpm;
    }

    public void setRpm(int rpm) {
        this.rpm = rpm;
    }

    public String getFormato() {
        return "Vinil";
    }

    public String toString() {
        return super.toString() + " | " + rpm + " rpm";
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (super.equals(obj)) {
            MusicaVinil m = (MusicaVinil) obj;
            iguais = this.rpm == m.rpm;
        }
        return iguais;
    }

    public MusicaVinil clone() {
        MusicaVinil copia = new MusicaVinil(getTitulo(), getArtista(), getAlbum(), getDuracao(),
                getDataAquisicao(), getLocalizacao(), (Categoria) getCategoria().clone(), rpm);
        copia.setId(getId());
        copia.setDesaparecida(isDesaparecida());
        return copia;
    }
}
