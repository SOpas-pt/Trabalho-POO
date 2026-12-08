package musicas;

import java.io.Serializable;

/**
 * Um amigo ou conhecido a quem se podem emprestar musicas.
 */
public class Pessoa implements Serializable {

    // variaveis de instancia
    private String nome;
    private String contacto; // telefone ou email

    // construtores
    public Pessoa() {
        nome = "";
        contacto = "";
    }

    public Pessoa(String nome, String contacto) {
        this.nome = nome;
        this.contacto = contacto;
    }

    // metodos de instancia
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }

    public String toString() {
        return "Nome: " + nome + " Contacto: " + contacto;
    }

    // duas pessoas sao a mesma se tiverem o mesmo nome
    public boolean equals(Object obj) {
        boolean iguais = false;
        if (obj != null && this.getClass() == obj.getClass()) {
            Pessoa p = (Pessoa) obj;
            iguais = this.nome.equals(p.nome);
        }
        return iguais;
    }

    public Object clone() {
        return new Pessoa(this.nome, this.contacto);
    }
}
