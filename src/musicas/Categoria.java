package musicas;

import java.io.Serializable;

/**
 * Categoria (genero) em que se classifica uma musica. Ex.: "Rock", "Pop".
 */
public class Categoria implements Serializable {

    private String nome;

    public Categoria() {
        nome = "";
    }

    public Categoria(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String toString() {
        return nome;
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (obj != null && this.getClass() == obj.getClass()) {
            Categoria c = (Categoria) obj;
            iguais = this.nome.equalsIgnoreCase(c.nome);
        }
        return iguais;
    }

    public Object clone() {
        return new Categoria(this.nome);
    }
}
