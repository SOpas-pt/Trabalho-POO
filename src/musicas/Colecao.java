package musicas;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Contem tudo o que a aplicacao guarda: musicas, categorias, pessoas e
 * emprestimos. E este objeto que e gravado no ficheiro (ver Ficheiros).
 * Nao le nem escreve nada no ecra: serve tanto o menu de texto como a
 * interface grafica.
 */
public class Colecao implements Serializable {

    private ArrayList<Musica> musicas;
    private ArrayList<Categoria> categorias;
    private GestorEmprestimos gestor;
    private int proximoId;

    public Colecao() {
        musicas = new ArrayList<Musica>();
        categorias = new ArrayList<Categoria>();
        gestor = new GestorEmprestimos();
        proximoId = 1;
        categorias.add(new Categoria("Pop"));
        categorias.add(new Categoria("Rock"));
        categorias.add(new Categoria("Hip-Hop"));
        categorias.add(new Categoria("Classica"));
        categorias.add(new Categoria("Outros"));
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    public GestorEmprestimos getGestor() {
        return gestor;
    }

    // ---------- categorias ----------

    // devolve false se a categoria ja existir
    public boolean adicionarCategoria(Categoria c) {
        if (categorias.contains(c)) {
            return false;
        }
        categorias.add(c);
        return true;
    }

    // ---------- musicas (aquisicoes, remocoes, desaparecimentos) ----------

    // regista a aquisicao de uma musica; atribui-lhe o id e devolve-o
    public int adicionarMusica(Musica m) {
        m.setId(proximoId);
        proximoId++;
        adicionarCategoria(m.getCategoria());
        musicas.add(m);
        return m.getId();
    }

    // devolve null se nao existir
    public Musica procurarPorId(int id) {
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getId() == id) {
                return musicas.get(i);
            }
        }
        return null;
    }

    public void removerMusica(int id) throws MusicaNaoExisteException, MusicaJaEmprestadaException {
        Musica m = procurarPorId(id);
        if (m == null) {
            throw new MusicaNaoExisteException();
        }
        if (gestor.isEmprestada(m)) {
            throw new MusicaJaEmprestadaException("Nao se pode remover: a musica esta emprestada");
        }
        musicas.remove(m);
    }

    public void marcarDesaparecida(int id) throws MusicaNaoExisteException {
        Musica m = procurarPorId(id);
        if (m == null) {
            throw new MusicaNaoExisteException();
        }
        m.setDesaparecida(true);
    }

    // ---------- pesquisas ----------

    public ArrayList<Musica> procurarPorTitulo(String texto) {
        ArrayList<Musica> res = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                res.add(musicas.get(i));
            }
        }
        return res;
    }

    public ArrayList<Musica> procurarPorArtista(String texto) {
        ArrayList<Musica> res = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getArtista().toLowerCase().contains(texto.toLowerCase())) {
                res.add(musicas.get(i));
            }
        }
        return res;
    }

    public ArrayList<Musica> listarPorCategoria(Categoria c) {
        ArrayList<Musica> res = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getCategoria().equals(c)) {
                res.add(musicas.get(i));
            }
        }
        return res;
    }

    // formato: "CD", "Vinil" ou "Digital"
    public ArrayList<Musica> listarPorFormato(String formato) {
        ArrayList<Musica> res = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getFormato().equalsIgnoreCase(formato)) {
                res.add(musicas.get(i));
            }
        }
        return res;
    }

    // nao desaparecidas e nao emprestadas
    public ArrayList<Musica> listarDisponiveis() {
        ArrayList<Musica> res = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            Musica m = musicas.get(i);
            if (!m.isDesaparecida() && !gestor.isEmprestada(m)) {
                res.add(m);
            }
        }
        return res;
    }

    public ArrayList<Musica> listarEmprestadas() {
        ArrayList<Musica> res = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            if (gestor.isEmprestada(musicas.get(i))) {
                res.add(musicas.get(i));
            }
        }
        return res;
    }

    public ArrayList<Musica> listarDesaparecidas() {
        ArrayList<Musica> res = new ArrayList<Musica>();
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).isDesaparecida()) {
                res.add(musicas.get(i));
            }
        }
        return res;
    }

    // ---------- estatisticas ----------

    public int totalMusicas() {
        return musicas.size();
    }

    // duracao total da colecao, em segundos
    public int duracaoTotal() {
        int total = 0;
        for (int i = 0; i < musicas.size(); i++) {
            total = total + musicas.get(i).getDuracao();
        }
        return total;
    }

    public int contarPorCategoria(Categoria c) {
        return listarPorCategoria(c).size();
    }

    // ---------- emprestimos (usam o gestor) ----------

    public void emprestar(int idMusica, Pessoa p, LocalDate dataPrevista)
            throws MusicaNaoExisteException, MusicaJaEmprestadaException,
            MusicaDesaparecidaException, DataInvalidaException {
        Musica m = procurarPorId(idMusica);
        if (m == null) {
            throw new MusicaNaoExisteException();
        }
        gestor.emprestar(m, p, LocalDate.now(), dataPrevista);
    }

    public void devolver(int idMusica, LocalDate data)
            throws MusicaNaoExisteException, EmprestimoNaoExisteException, DataInvalidaException {
        Musica m = procurarPorId(idMusica);
        if (m == null) {
            throw new MusicaNaoExisteException();
        }
        gestor.devolver(m, data);
    }

    public boolean isEmprestada(Musica m) {
        return gestor.isEmprestada(m);
    }
}
