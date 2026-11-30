package musicas;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Emprestimo de uma musica a uma pessoa.
 * Enquanto a musica nao for devolvida, dataDevolucao e null.
 */
public class Emprestimo implements Serializable {

    private Musica musica;
    private Pessoa pessoa;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista; // data em que deve ser devolvida
    private LocalDate dataDevolucao; // null enquanto nao for devolvida

    public Emprestimo(Musica musica, Pessoa pessoa, LocalDate dataEmprestimo, LocalDate dataPrevista) {
        this.musica = musica;
        this.pessoa = pessoa;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = dataPrevista;
        this.dataDevolucao = null;
    }

    public Musica getMusica() {
        return musica;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public void setDataPrevista(LocalDate dataPrevista) {
        this.dataPrevista = dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public boolean isDevolvido() {
        return dataDevolucao != null;
    }

    public void devolver(LocalDate data) {
        this.dataDevolucao = data;
    }

    // em curso e ja passou a data prevista
    public boolean isAtrasado() {
        return dataDevolucao == null && LocalDate.now().isAfter(dataPrevista);
    }

    public String toString() {
        String s = musica.getTitulo() + " -> " + pessoa.getNome() + " | emprestada em "
                + dataEmprestimo + ", devolver ate " + dataPrevista;
        if (isDevolvido()) {
            s = s + " | devolvida em " + dataDevolucao;
        } else if (isAtrasado()) {
            s = s + " | ATRASADA";
        }
        return s;
    }

    public boolean equals(Object obj) {
        boolean iguais = false;
        if (obj != null && this.getClass() == obj.getClass()) {
            Emprestimo e = (Emprestimo) obj;
            iguais = this.musica.equals(e.musica) && this.pessoa.equals(e.pessoa)
                    && this.dataEmprestimo.equals(e.dataEmprestimo);
        }
        return iguais;
    }
}
