package musicas;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Guarda as pessoas e os emprestimos (em curso e ja devolvidos).
 * A Colecao tem um objeto desta classe.
 */
public class GestorEmprestimos implements Serializable {

    private ArrayList<Pessoa> pessoas;
    private ArrayList<Emprestimo> emprestimos;

    public GestorEmprestimos() {
        pessoas = new ArrayList<Pessoa>();
        emprestimos = new ArrayList<Emprestimo>();
    }

    public ArrayList<Pessoa> getPessoas() {
        return pessoas;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    // ---------- pessoas ----------

    // devolve false se ja existir uma pessoa com esse nome
    public boolean adicionarPessoa(Pessoa p) {
        if (pessoas.contains(p)) {
            return false;
        }
        pessoas.add(p);
        return true;
    }

    // se a pessoa ja existe devolve a que esta guardada; senao guarda e devolve p
    public Pessoa registarPessoa(Pessoa p) {
        int pos = pessoas.indexOf(p);
        if (pos >= 0) {
            return pessoas.get(pos);
        }
        pessoas.add(p);
        return p;
    }

    public Pessoa procurarPessoa(String nome) {
        for (int i = 0; i < pessoas.size(); i++) {
            if (pessoas.get(i).getNome().equalsIgnoreCase(nome)) {
                return pessoas.get(i);
            }
        }
        return null;
    }

    // so remove se a pessoa nao tiver emprestimos em curso
    public boolean removerPessoa(Pessoa p) {
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            if (e.getPessoa().equals(p) && !e.isDevolvido()) {
                return false;
            }
        }
        return pessoas.remove(p);
    }

    // ---------- emprestimos ----------

    // emprestimo em curso desta musica (null se nao estiver emprestada)
    public Emprestimo getEmprestimoAtivo(Musica m) {
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            if (e.getMusica() == m && !e.isDevolvido()) {
                return e;
            }
        }
        return null;
    }

    public boolean isEmprestada(Musica m) {
        return getEmprestimoAtivo(m) != null;
    }

    public void emprestar(Musica m, Pessoa p, LocalDate dataEmprestimo, LocalDate dataPrevista)
            throws MusicaJaEmprestadaException, MusicaDesaparecidaException, DataInvalidaException {
        if (m.isDesaparecida()) {
            throw new MusicaDesaparecidaException();
        }
        if (isEmprestada(m)) {
            throw new MusicaJaEmprestadaException();
        }
        if (dataEmprestimo.isAfter(LocalDate.now())) {
            throw new DataInvalidaException("A data de emprestimo nao pode ser no futuro");
        }
        if (dataPrevista.isBefore(dataEmprestimo)) {
            throw new DataInvalidaException("A data prevista de devolucao e anterior ao emprestimo");
        }
        Pessoa pessoa = registarPessoa(p);
        emprestimos.add(new Emprestimo(m, pessoa, dataEmprestimo, dataPrevista));
    }

    public void devolver(Musica m, LocalDate data)
            throws EmprestimoNaoExisteException, DataInvalidaException {
        Emprestimo e = getEmprestimoAtivo(m);
        if (e == null) {
            throw new EmprestimoNaoExisteException();
        }
        if (data.isBefore(e.getDataEmprestimo())) {
            throw new DataInvalidaException("A data de devolucao e anterior ao emprestimo");
        }
        e.devolver(data);
    }

    // ---------- listagens ----------

    public ArrayList<Emprestimo> listarAtivos() {
        ArrayList<Emprestimo> res = new ArrayList<Emprestimo>();
        for (int i = 0; i < emprestimos.size(); i++) {
            if (!emprestimos.get(i).isDevolvido()) {
                res.add(emprestimos.get(i));
            }
        }
        return res;
    }

    public ArrayList<Emprestimo> listarAtrasados() {
        ArrayList<Emprestimo> res = new ArrayList<Emprestimo>();
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).isAtrasado()) {
                res.add(emprestimos.get(i));
            }
        }
        return res;
    }

    public ArrayList<Emprestimo> listarPorPessoa(Pessoa p) {
        ArrayList<Emprestimo> res = new ArrayList<Emprestimo>();
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).getPessoa().equals(p)) {
                res.add(emprestimos.get(i));
            }
        }
        return res;
    }

    // historico de emprestimos de uma musica
    public ArrayList<Emprestimo> listarPorMusica(Musica m) {
        ArrayList<Emprestimo> res = new ArrayList<Emprestimo>();
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).getMusica() == m) {
                res.add(emprestimos.get(i));
            }
        }
        return res;
    }
}
