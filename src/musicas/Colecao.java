package musicas;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * A Colecao guarda todas as musicas e todos os emprestimos.
 * Nao le do teclado nem escreve no ecra: os dados chegam por parametro e os
 * resultados saem por return ou excecao. Assim a mesma Colecao serve o menu de
 * texto e a interface grafica.
 * E gravada num unico ficheiro, por isso os emprestimos continuam a apontar
 * para as mesmas musicas depois de lidos.
 */
public class Colecao implements Serializable {

    // variaveis de instancia
    private ArrayList<Musica> musicas;
    private ArrayList<Emprestimo> emprestimos;
    private ArrayList<Pessoa> pessoas; // lista de amigos

    // construtores
    public Colecao() {
        musicas = new ArrayList<Musica>();
        emprestimos = new ArrayList<Emprestimo>();
        pessoas = new ArrayList<Pessoa>();
    }

    // ---------------------------------------------------------------- musicas

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public ArrayList<Pessoa> getPessoas() {
        return pessoas;
    }

    public int numeroMusicas() {
        return musicas.size();
    }

    public void adicionarMusica(Musica m) throws MusicaJaExisteException {
        if (musicas.contains(m)) {
            throw new MusicaJaExisteException();
        }
        musicas.add(m);
    }

    // remove a musica e os emprestimos que lhe dizem respeito
    public void removerMusica(Musica m) throws MusicaNaoExisteException {
        if (!musicas.contains(m)) {
            throw new MusicaNaoExisteException();
        }
        for (int i = emprestimos.size() - 1; i >= 0; i--) {
            if (emprestimos.get(i).getMusica() == m) {
                emprestimos.remove(i);
            }
        }
        musicas.remove(m);
    }

    // musicas cujo titulo, artista ou album contem o texto (sem distinguir maiusculas)
    public ArrayList<Musica> pesquisar(String texto) {
        ArrayList<Musica> resultado = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            if (Auxiliar.contem(m.getTitulo(), texto)
                    || Auxiliar.contem(m.getArtista(), texto)
                    || Auxiliar.contem(m.getAlbum(), texto)) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // ------------------------------------------------------------- categorias

    // lista das categorias que existem (sem repetidas)
    public ArrayList<String> getCategorias() {
        ArrayList<String> categorias = new ArrayList<String>();
        for (int i = 0; i < musicas.size(); i++) {
            String c = musicas.get(i).getCategoria();
            boolean existe = false;
            for (int j = 0; j < categorias.size(); j++) {
                if (Auxiliar.iguaisSemMaiusculas(categorias.get(j), c)) {
                    existe = true;
                }
            }
            if (!c.equals("") && !existe) {
                categorias.add(c);
            }
        }
        return categorias;
    }

    public ArrayList<Musica> listarPorCategoria(String categoria) {
        ArrayList<Musica> resultado = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            if (Auxiliar.iguaisSemMaiusculas(m.getCategoria(), categoria)) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // ------------------------------------------------------------- aquisicoes

    // musicas adquiridas entre duas datas (inclusive)
    public ArrayList<Musica> listarAdquiridasEntre(LocalDate inicio, LocalDate fim)
            throws DataInvalidaException {
        if (Auxiliar.antes(fim, inicio)) {
            throw new DataInvalidaException("A data final e anterior a data inicial");
        }
        ArrayList<Musica> resultado = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            if (!Auxiliar.antes(m.getDataAquisicao(), inicio) && !Auxiliar.antes(fim, m.getDataAquisicao())) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // ------------------------------------------------------------ desaparecidas

    public void marcarDesaparecida(Musica m) throws MusicaNaoExisteException {
        if (!musicas.contains(m)) {
            throw new MusicaNaoExisteException();
        }
        m.setDesaparecida(true);
    }

    public void marcarEncontrada(Musica m) throws MusicaNaoExisteException {
        if (!musicas.contains(m)) {
            throw new MusicaNaoExisteException();
        }
        m.setDesaparecida(false);
    }

    public ArrayList<Musica> listarDesaparecidas() {
        ArrayList<Musica> resultado = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            if (m.isDesaparecida()) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // ------------------------------------------------------------- emprestimos

    public void registarEmprestimo(Musica m, Pessoa pessoa, LocalDate dataEmprestimo,
            LocalDate dataPrevista)
            throws MusicaNaoExisteException, PessoaNaoExisteException,
            MusicaDesaparecidaException, MusicaJaEmprestadaException, DataInvalidaException {
        if (!musicas.contains(m)) {
            throw new MusicaNaoExisteException();
        }
        if (!pessoas.contains(pessoa)) {
            throw new PessoaNaoExisteException();
        }
        if (m.isDesaparecida()) {
            throw new MusicaDesaparecidaException();
        }
        if (m.isEmprestada()) {
            throw new MusicaJaEmprestadaException();
        }
        if (Auxiliar.antes(dataPrevista, dataEmprestimo)) {
            throw new DataInvalidaException(
                    "A data de devolucao nao pode ser anterior a data do emprestimo");
        }
        emprestimos.add(new Emprestimo(m, pessoa, dataEmprestimo, dataPrevista));
        m.setEmprestada(true);
    }

    public void registarDevolucao(Musica m, LocalDate data)
            throws MusicaNaoExisteException, EmprestimoNaoExisteException,
            DataInvalidaException {
        if (!musicas.contains(m)) {
            throw new MusicaNaoExisteException();
        }
        Emprestimo e = procurarEmprestimoEmCurso(m);
        if (e == null) {
            throw new EmprestimoNaoExisteException();
        }
        if (Auxiliar.antes(data, e.getDataEmprestimo())) {
            throw new DataInvalidaException(
                    "A data de devolucao e anterior a data do emprestimo");
        }
        e.devolver(data);
        m.setEmprestada(false);
    }

    // emprestimo ainda nao devolvido desta musica (null se nao existir)
    public Emprestimo procurarEmprestimoEmCurso(Musica m) {
        Emprestimo resultado = null;
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            if (e.getMusica() == m && !e.isDevolvido()) {
                resultado = e;
            }
        }
        return resultado;
    }

    public ArrayList<Emprestimo> listarEmprestimosEmCurso() {
        ArrayList<Emprestimo> resultado = new ArrayList<Emprestimo>();
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            if (!e.isDevolvido()) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    public ArrayList<Emprestimo> listarEmprestimosAtrasados() {
        ArrayList<Emprestimo> resultado = new ArrayList<Emprestimo>();
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            if (e.isAtrasado()) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // musicas que podem ser emprestadas agora
    public ArrayList<Musica> listarDisponiveis() {
        ArrayList<Musica> resultado = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            if (!m.isEmprestada() && !m.isDesaparecida()) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // ----------------------------------------------------------------- amigos

    public void adicionarPessoa(Pessoa p) throws PessoaJaExisteException {
        if (pessoas.contains(p)) {
            throw new PessoaJaExisteException();
        }
        pessoas.add(p);
    }

    // so se pode remover um amigo que nao tenha musicas por devolver
    public void removerPessoa(Pessoa p) throws PessoaNaoExisteException, PessoaTemEmprestimosException {
        if (!pessoas.contains(p)) {
            throw new PessoaNaoExisteException();
        }
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).getPessoa() == p && !emprestimos.get(i).isDevolvido()) {
                throw new PessoaTemEmprestimosException();
            }
        }
        pessoas.remove(p);
    }

    // todos os emprestimos (devolvidos ou nao) feitos a um amigo
    public ArrayList<Emprestimo> listarEmprestimosDaPessoa(Pessoa p) {
        ArrayList<Emprestimo> resultado = new ArrayList<Emprestimo>();
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).getPessoa() == p) {
                resultado.add(emprestimos.get(i));
            }
        }
        return resultado;
    }

    // ------------------------------------------------------------- estatisticas

    // duracao total de todas as musicas, em segundos
    public int duracaoTotal() {
        int total = 0;
        for (int i = 0; i < musicas.size(); i++) {
            total = total + musicas.get(i).getDuracao();
        }
        return total;
    }

    public String duracaoTotalFormatada() {
        int total = duracaoTotal();
        int horas = total / 3600;
        int minutos = (total % 3600) / 60;
        int segundos = total % 60;
        return horas + "h " + minutos + "min " + segundos + "s";
    }

    // formato: "CD" ou "Digital"
    public int contarPorFormato(String formato) {
        int n = 0;
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getFormato().equals(formato)) {
                n++;
            }
        }
        return n;
    }

    public int contarPorCategoria(String categoria) {
        return listarPorCategoria(categoria).size();
    }

    public int numeroEmprestadas() {
        int n = 0;
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).isEmprestada()) {
                n++;
            }
        }
        return n;
    }

    public int numeroEmprestimosDaMusica(Musica m) {
        int n = 0;
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).getMusica() == m) {
                n++;
            }
        }
        return n;
    }

    // musica que foi emprestada mais vezes (null se nunca houve emprestimos)
    public Musica musicaMaisEmprestada() {
        Musica melhor = null;
        int max = 0;
        for (int i = 0; i < musicas.size(); i++) {
            int n = numeroEmprestimosDaMusica(musicas.get(i));
            if (n > max) {
                max = n;
                melhor = musicas.get(i);
            }
        }
        return melhor;
    }

    // amigo com mais emprestimos (null se nunca houve emprestimos)
    public Pessoa amigoComMaisEmprestimos() {
        Pessoa melhor = null;
        int max = 0;
        for (int i = 0; i < pessoas.size(); i++) {
            int n = listarEmprestimosDaPessoa(pessoas.get(i)).size();
            if (n > max) {
                max = n;
                melhor = pessoas.get(i);
            }
        }
        return melhor;
    }

    // texto com todas as estatisticas (usado no menu de texto e na interface grafica)
    public String estatisticas() {
        String s = "MUSICAS\n";
        s = s + "  Total: " + musicas.size() + "\n";
        s = s + "  Disponiveis: " + listarDisponiveis().size() + "\n";
        s = s + "  Emprestadas: " + numeroEmprestadas() + "\n";
        s = s + "  Desaparecidas: " + listarDesaparecidas().size() + "\n";
        s = s + "  Duracao total: " + duracaoTotalFormatada() + "\n";
        s = s + "  CD: " + contarPorFormato("CD") + "  Digital: " + contarPorFormato("Digital") + "\n";
        s = s + "\nCATEGORIAS\n";
        ArrayList<String> categorias = getCategorias();
        if (categorias.size() == 0) {
            s = s + "  (sem categorias)\n";
        }
        for (int i = 0; i < categorias.size(); i++) {
            s = s + "  " + categorias.get(i) + ": " + contarPorCategoria(categorias.get(i)) + "\n";
        }
        s = s + "\nEMPRESTIMOS\n";
        s = s + "  Total: " + emprestimos.size() + "\n";
        s = s + "  Em curso: " + listarEmprestimosEmCurso().size() + "\n";
        s = s + "  Atrasados: " + listarEmprestimosAtrasados().size() + "\n";
        Musica m = musicaMaisEmprestada();
        if (m == null) {
            s = s + "  Musica mais emprestada: (nenhuma)\n";
        } else {
            s = s + "  Musica mais emprestada: " + m.getTitulo() + " ("
                    + numeroEmprestimosDaMusica(m) + " vezes)\n";
        }
        s = s + "\nAMIGOS\n";
        s = s + "  Total: " + pessoas.size() + "\n";
        Pessoa p = amigoComMaisEmprestimos();
        if (p == null) {
            s = s + "  Amigo com mais emprestimos: (nenhum)\n";
        } else {
            s = s + "  Amigo com mais emprestimos: " + p.getNome() + " ("
                    + listarEmprestimosDaPessoa(p).size() + ")\n";
        }
        return s;
    }
}
