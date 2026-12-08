/*
 * Trabalho Pratico de POO 2026/2027 - Tema: As minhas musicas
 * Grupo G06 
 *
 * Elementos do grupo:
 *   - Tomás Leal 53733
 *   - Gonçalo Simoes 52091
 *   - José Baltazar 53590 
 *   - Tomás Santos 54577 
 */

package musicas;

import java.time.LocalDate;

/**
 * Teste da Colecao sem menus: cria musicas, faz emprestimos e devolucoes,
 * provoca as excecoes e grava/le o ficheiro.
 */
public class TesteColecao {

    public static void main(String[] args) {
        Colecao colecao = new Colecao();

        Musica m1 = new MusicaCD("Bohemian Rhapsody", "Queen", "A Night at the Opera", 355,
                "Rock", "Estante 1", LocalDate.of(2024, 3, 10), "EMI");
        Musica m2 = new MusicaDigital("Billie Jean", "Michael Jackson", "Thriller", 294,
                "Pop", "Pasta Musicas", LocalDate.of(2025, 1, 5), "mp3");
        Musica m3 = new MusicaCD("Hotel California", "Eagles", "Hotel California", 391,
                "Rock", "Estante 2", LocalDate.of(2023, 7, 20), "Asylum");

        try {
            colecao.adicionarMusica(m1);
            colecao.adicionarMusica(m2);
            colecao.adicionarMusica(m3);
            System.out.println("Musicas na colecao: " + colecao.numeroMusicas());
            colecao.adicionarMusica((MusicaCD) ((MusicaCD) m1).clone()); // repetida
        } catch (MusicaJaExisteException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        }

        System.out.println("Categorias: " + colecao.getCategorias());
        System.out.println("Rock: " + colecao.listarPorCategoria("Rock").size() + " musicas");
        System.out.println("Pesquisa 'queen': " + colecao.pesquisar("queen").size() + " musica(s)");

        // amigos
        Pessoa joao = new Pessoa("Joao", "910000001");
        Pessoa maria = new Pessoa("Maria", "910000002");
        Pessoa ana = new Pessoa("Ana", "910000003");
        try {
            colecao.adicionarPessoa(joao);
            colecao.adicionarPessoa(maria);
            colecao.adicionarPessoa(ana);
            System.out.println("Amigos: " + colecao.getPessoas().size());
            colecao.adicionarPessoa(new Pessoa("Joao", "999")); // repetido
        } catch (PessoaJaExisteException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        }

        try {
            colecao.registarEmprestimo(m1, joao, LocalDate.of(2026, 11, 1),
                    LocalDate.of(2026, 11, 15));
            System.out.println("Emprestimo registado: " + m1.getEstado());
            colecao.registarEmprestimo(m1, maria, LocalDate.now(), LocalDate.now());
        } catch (MusicaJaEmprestadaException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        try {
            colecao.registarEmprestimo(m2, ana, LocalDate.of(2026, 12, 10),
                    LocalDate.of(2026, 12, 1));
        } catch (DataInvalidaException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        System.out.println("Em curso: " + colecao.listarEmprestimosEmCurso());
        System.out.println("Atrasados: " + colecao.listarEmprestimosAtrasados().size());

        try {
            colecao.registarDevolucao(m1, LocalDate.of(2026, 11, 10));
            System.out.println("Devolvida: " + m1.getEstado());
            colecao.registarDevolucao(m1, LocalDate.now()); // ja nao esta emprestada
        } catch (EmprestimoNaoExisteException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        try {
            colecao.marcarDesaparecida(m3);
            System.out.println("Desaparecidas: " + colecao.listarDesaparecidas().size());
            colecao.registarEmprestimo(m3, maria, LocalDate.now(), LocalDate.now());
        } catch (MusicaDesaparecidaException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        try {
            System.out.println("Adquiridas em 2024-2025: "
                    + colecao.listarAdquiridasEntre(LocalDate.of(2024, 1, 1),
                            LocalDate.of(2025, 12, 31)).size());
        } catch (DataInvalidaException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        // remover amigo: joao ainda tem a musica m1? (ja foi devolvida) -> pode sair; maria nao tem nada
        try {
            colecao.registarEmprestimo(m2, ana, LocalDate.now(), LocalDate.now());
            colecao.removerPessoa(ana); // tem a musica m2 emprestada
        } catch (PessoaTemEmprestimosException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
        try {
            colecao.removerPessoa(maria);
            System.out.println("Amigo removido. Amigos: " + colecao.getPessoas().size());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        // estatisticas
        System.out.println(colecao.estatisticas());

        // ficheiros
        try {
            Ficheiros.guardar(colecao);
            Colecao lida = Ficheiros.carregar();
            System.out.println("Lidas do ficheiro: " + lida.numeroMusicas() + " musicas, "
                    + lida.getEmprestimos().size() + " emprestimo(s)");
            // a musica do emprestimo e a mesma que esta na lista (referencias mantidas)
            System.out.println("Referencias mantidas: "
                    + (lida.getEmprestimos().get(0).getMusica() == lida.getMusicas().get(0)));
            System.out.println("Amigos lidos: " + lida.getPessoas().size());
        } catch (Exception e) {
            System.out.println("Erro nos ficheiros: " + e.getMessage());
        }
    }
}
