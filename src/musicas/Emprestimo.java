package musicas;

import java.io.Serializable;
import java.time.LocalDate;

public class Emprestimo implements Serializable {

    // variaveis de instancia
    private Musica musica;
    private Pessoa pessoa; // amigo a quem foi emprestada
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista; // data em que deve ser devolvida
    private LocalDate dataDevolucao; // so tem valor depois de devolvida
    private boolean devolvido;

    // construtores
    public Emprestimo() {
        musica = null;
        pessoa = new Pessoa();
        dataEmprestimo = LocalDate.now();
        dataPrevista = LocalDate.now();
        dataDevolucao = null;
        devolvido = false;
    }

    public Emprestimo(Musica musica, Pessoa pessoa, LocalDate dataEmprestimo,
            LocalDate dataPrevista) {
        this.musica = musica;
        this.pessoa = pessoa;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = dataPrevista;
        this.dataDevolucao = null;
        this.devolvido = false;
    }

    // metodos de instancia
    public Musica getMusica() { return musica; }
    public void setMusica(Musica musica) { this.musica = musica; }
    public Pessoa getPessoa() { return pessoa; }
    public void setPessoa(Pessoa pessoa) { this.pessoa = pessoa; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }
    public LocalDate getDataPrevista() { return dataPrevista; }
    public void setDataPrevista(LocalDate dataPrevista) { this.dataPrevista = dataPrevista; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public boolean isDevolvido() { return devolvido; }

    // regista a devolucao
    public void devolver(LocalDate data) {
        this.dataDevolucao = data;
        this.devolvido = true;
    }

    // ainda nao foi devolvida e ja passou a data prevista
    public boolean isAtrasado() {
        return !devolvido && Auxiliar.antes(dataPrevista, LocalDate.now());
    }

    // titulo da musica (usado na interface grafica)
    public String getTituloMusica() {
        return musica.getTitulo();
    }

    // nome do amigo (usado na interface grafica)
    public String getNomePessoa() {
        return pessoa.getNome();
    }

    // estado do emprestimo (usado na interface grafica)
    public String getEstado() {
        String estado = "Em curso";
        if (devolvido) {
            estado = "Devolvido";
        } else if (isAtrasado()) {
            estado = "Atrasado";
        }
        return estado;
    }

    public String toString() {
        String s = musica.getTitulo() + " -> " + pessoa.getNome() + " | emprestada em " + dataEmprestimo
                + ", devolver ate " + dataPrevista;
        if (devolvido) {
            s = s + " | devolvida em " + dataDevolucao;
        } else if (isAtrasado()) {
            s = s + " | ATRASADA";
        }
        return s;
    }

    // dois emprestimos sao iguais se for a mesma musica, a mesma pessoa e a mesma data
    public boolean equals(Object obj) {
        boolean iguais = false;
        if (obj != null && this.getClass() == obj.getClass()) {
            Emprestimo e = (Emprestimo) obj;
            iguais = this.musica.equals(e.musica) && this.pessoa.equals(e.pessoa)
                    && this.dataEmprestimo.equals(e.dataEmprestimo);
        }
        return iguais;
    }

    public Object clone() {
        // cada subclasse de Musica tem o seu clone (T06: instanceof e cast)
        Musica copiaMusica = null;
        if (this.musica instanceof MusicaCD) {
            copiaMusica = (MusicaCD) ((MusicaCD) this.musica).clone();
        } else if (this.musica instanceof MusicaDigital) {
            copiaMusica = (MusicaDigital) ((MusicaDigital) this.musica).clone();
        }
        Emprestimo copia = new Emprestimo(copiaMusica, (Pessoa) this.pessoa.clone(),
                this.dataEmprestimo, this.dataPrevista);
        if (this.devolvido) {
            copia.devolver(this.dataDevolucao);
        }
        return copia;
    }
}
