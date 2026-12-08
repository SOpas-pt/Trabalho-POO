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
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainTexto {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Colecao colecao = new Colecao();
        try {
            colecao = Ficheiros.carregar();
        } catch (Exception e) {
            System.out.println("Nao foi possivel ler o ficheiro: " + e.getMessage());
        }

        int opcao = -1;
        while (opcao != 0) {
            mostrarMenu();
            opcao = lerInt("Opcao: ");
            switch (opcao) {
                case 1: adicionarMusica(colecao); break;
                case 2: listar("Todas as musicas", colecao.getMusicas()); break;
                case 3: pesquisar(colecao); break;
                case 4: listarPorCategoria(colecao); break;
                case 5: removerMusica(colecao); break;
                case 6: registarEmprestimo(colecao); break;
                case 7: registarDevolucao(colecao); break;
                case 8: listarEmprestimos("Emprestimos em curso", colecao.listarEmprestimosEmCurso()); break;
                case 9: listarEmprestimos("Emprestimos atrasados", colecao.listarEmprestimosAtrasados()); break;
                case 10: marcarDesaparecida(colecao); break;
                case 11: marcarEncontrada(colecao); break;
                case 12: listar("Musicas desaparecidas", colecao.listarDesaparecidas()); break;
                case 13: listarAquisicoes(colecao); break;
                case 14: adicionarAmigo(colecao); break;
                case 15: listarAmigos(colecao); break;
                case 16: removerAmigo(colecao); break;
                case 17: System.out.println(colecao.estatisticas()); break;
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
            // grava depois de cada operacao
            try {
                Ficheiros.guardar(colecao);
            } catch (Exception e) {
                System.out.println("Erro ao gravar o ficheiro: " + e.getMessage());
            }
        }
        System.out.println("Ate breve!");
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== AS MINHAS MUSICAS =====");
        System.out.println(" 1 - Adicionar musica");
        System.out.println(" 2 - Listar todas as musicas");
        System.out.println(" 3 - Pesquisar (titulo, artista ou album)");
        System.out.println(" 4 - Listar por categoria");
        System.out.println(" 5 - Remover musica");
        System.out.println(" 6 - Registar emprestimo");
        System.out.println(" 7 - Registar devolucao");
        System.out.println(" 8 - Ver emprestimos em curso");
        System.out.println(" 9 - Ver emprestimos atrasados");
        System.out.println("10 - Marcar musica como desaparecida");
        System.out.println("11 - Marcar musica como encontrada");
        System.out.println("12 - Ver musicas desaparecidas");
        System.out.println("13 - Ver musicas adquiridas entre duas datas");
        System.out.println("14 - Registar amigo");
        System.out.println("15 - Ver amigos");
        System.out.println("16 - Remover amigo");
        System.out.println("17 - Ver estatisticas");
        System.out.println(" 0 - Sair");
    }

    // ---------------------------------------------------------- leitura de dados

    private static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return sc.nextLine().trim();
    }

    private static int lerInt(String pergunta) {
        int n = -1;
        try {
            n = Integer.parseInt(lerTexto(pergunta));
        } catch (NumberFormatException e) {
            n = -1;
        }
        return n;
    }

    // pede uma data no formato aaaa-mm-dd; devolve null se estiver mal escrita
    private static LocalDate lerData(String pergunta) {
        LocalDate data = null;
        try {
            data = LocalDate.parse(lerTexto(pergunta + " (aaaa-mm-dd): "));
        } catch (DateTimeParseException e) {
            System.out.println("Data mal escrita.");
        }
        return data;
    }

    // mostra a lista numerada e pede o numero; devolve null se nao escolher nenhuma
    private static Musica escolherMusica(ArrayList<Musica> lista) {
        Musica escolhida = null;
        if (lista.size() == 0) {
            System.out.println("Nao ha musicas para escolher.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i + 1) + " - " + lista.get(i).getTitulo() + " ("
                        + lista.get(i).getArtista() + ") [" + lista.get(i).getEstado() + "]");
            }
            int n = lerInt("Numero da musica: ");
            if (n >= 1 && n <= lista.size()) {
                escolhida = lista.get(n - 1);
            } else {
                System.out.println("Numero invalido.");
            }
        }
        return escolhida;
    }

    // mostra os amigos numerados e pede o numero; devolve null se nao escolher nenhum
    private static Pessoa escolherPessoa(ArrayList<Pessoa> lista) {
        Pessoa escolhida = null;
        if (lista.size() == 0) {
            System.out.println("Ainda nao ha amigos registados (opcao 14).");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i + 1) + " - " + lista.get(i).getNome());
            }
            int n = lerInt("Numero do amigo: ");
            if (n >= 1 && n <= lista.size()) {
                escolhida = lista.get(n - 1);
            } else {
                System.out.println("Numero invalido.");
            }
        }
        return escolhida;
    }

    // ------------------------------------------------------------------ opcoes

    private static void adicionarMusica(Colecao colecao) {
        int tipo = lerInt("Formato (1 - CD, 2 - Digital): ");
        if (tipo != 1 && tipo != 2) {
            System.out.println("Formato invalido.");
            return;
        }
        String titulo = lerTexto("Titulo: ");
        String artista = lerTexto("Artista: ");
        String album = lerTexto("Album: ");
        int duracao = lerInt("Duracao em segundos: ");
        String categoria = lerTexto("Categoria: ");
        String localizacao = lerTexto("Localizacao (onde esta guardada): ");
        LocalDate data = lerData("Data de aquisicao");
        if (data == null || duracao < 0 || titulo.equals("")) {
            System.out.println("Dados invalidos. A musica nao foi adicionada.");
            return;
        }
        Musica m;
        if (tipo == 1) {
            String editora = lerTexto("Editora: ");
            m = new MusicaCD(titulo, artista, album, duracao, categoria, localizacao, data, editora);
        } else {
            String ficheiro = lerTexto("Formato do ficheiro (mp3, flac, ...): ");
            m = new MusicaDigital(titulo, artista, album, duracao, categoria, localizacao, data, ficheiro);
        }
        try {
            colecao.adicionarMusica(m);
            System.out.println("Musica adicionada.");
        } catch (MusicaJaExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listar(String titulo, ArrayList<Musica> lista) {
        System.out.println("--- " + titulo + " (" + lista.size() + ") ---");
        for (int i = 0; i < lista.size(); i++) {
            Musica m = lista.get(i);
            System.out.println("[" + m.getFormato() + "] " + m);
        }
    }

    private static void listarEmprestimos(String titulo, ArrayList<Emprestimo> lista) {
        System.out.println("--- " + titulo + " (" + lista.size() + ") ---");
        for (int i = 0; i < lista.size(); i++) {
            Emprestimo e = lista.get(i);
            System.out.println(e);
        }
    }

    private static void pesquisar(Colecao colecao) {
        String texto = lerTexto("Texto a pesquisar: ");
        listar("Resultado da pesquisa", colecao.pesquisar(texto));
    }

    private static void listarPorCategoria(Colecao colecao) {
        System.out.println("Categorias: " + colecao.getCategorias());
        String categoria = lerTexto("Categoria: ");
        listar("Categoria " + categoria, colecao.listarPorCategoria(categoria));
    }

    private static void removerMusica(Colecao colecao) {
        Musica m = escolherMusica(colecao.getMusicas());
        if (m != null) {
            try {
                colecao.removerMusica(m);
                System.out.println("Musica removida.");
            } catch (MusicaNaoExisteException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private static void registarEmprestimo(Colecao colecao) {
        Musica m = escolherMusica(colecao.listarDisponiveis());
        if (m == null) {
            return;
        }
        Pessoa pessoa = escolherPessoa(colecao.getPessoas());
        LocalDate inicio = lerData("Data do emprestimo");
        LocalDate fim = lerData("Data prevista de devolucao");
        if (inicio == null || fim == null || pessoa == null) {
            System.out.println("Dados invalidos. O emprestimo nao foi registado.");
            return;
        }
        try {
            colecao.registarEmprestimo(m, pessoa, inicio, fim);
            System.out.println("Emprestimo registado.");
        } catch (MusicaNaoExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (PessoaNaoExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (MusicaDesaparecidaException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (MusicaJaEmprestadaException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (DataInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void registarDevolucao(Colecao colecao) {
        ArrayList<Musica> emprestadas = new ArrayList<Musica>();
        ArrayList<Emprestimo> emCurso = colecao.listarEmprestimosEmCurso();
        for (int i = 0; i < emCurso.size(); i++) {
            Emprestimo e = emCurso.get(i);
            emprestadas.add(e.getMusica());
        }
        Musica m = escolherMusica(emprestadas);
        if (m == null) {
            return;
        }
        LocalDate data = lerData("Data da devolucao");
        if (data == null) {
            return;
        }
        try {
            colecao.registarDevolucao(m, data);
            System.out.println("Devolucao registada.");
        } catch (MusicaNaoExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (EmprestimoNaoExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (DataInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void marcarDesaparecida(Colecao colecao) {
        Musica m = escolherMusica(colecao.getMusicas());
        if (m != null) {
            try {
                colecao.marcarDesaparecida(m);
                System.out.println("Musica marcada como desaparecida.");
            } catch (MusicaNaoExisteException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private static void marcarEncontrada(Colecao colecao) {
        Musica m = escolherMusica(colecao.listarDesaparecidas());
        if (m != null) {
            try {
                colecao.marcarEncontrada(m);
                System.out.println("Musica marcada como encontrada.");
            } catch (MusicaNaoExisteException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private static void listarAquisicoes(Colecao colecao) {
        LocalDate inicio = lerData("Data inicial");
        LocalDate fim = lerData("Data final");
        if (inicio == null || fim == null) {
            return;
        }
        try {
            listar("Adquiridas entre " + inicio + " e " + fim,
                    colecao.listarAdquiridasEntre(inicio, fim));
        } catch (DataInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void adicionarAmigo(Colecao colecao) {
        String nome = lerTexto("Nome: ");
        String contacto = lerTexto("Contacto (telefone ou email): ");
        if (nome.equals("")) {
            System.out.println("O nome nao pode ficar vazio.");
            return;
        }
        try {
            colecao.adicionarPessoa(new Pessoa(nome, contacto));
            System.out.println("Amigo registado.");
        } catch (PessoaJaExisteException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarAmigos(Colecao colecao) {
        ArrayList<Pessoa> lista = colecao.getPessoas();
        System.out.println("--- Amigos (" + lista.size() + ") ---");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i) + " | emprestimos: "
                    + colecao.listarEmprestimosDaPessoa(lista.get(i)).size());
        }
    }

    private static void removerAmigo(Colecao colecao) {
        Pessoa p = escolherPessoa(colecao.getPessoas());
        if (p != null) {
            try {
                colecao.removerPessoa(p);
                System.out.println("Amigo removido.");
            } catch (PessoaNaoExisteException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (PessoaTemEmprestimosException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
