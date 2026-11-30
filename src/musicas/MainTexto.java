/*
 * Trabalho Pratico de POO 2026/2027 - Grupo G99
 * Tema: As minhas musicas
 *
 * Elementos do grupo:
 *   - Nome 1 (n.º ......)
 *   - Nome 2 (n.º ......)
 *   - Nome 3 (n.º ......)
 *   - Nome 4 (n.º ......)
 *
 * Versao com interface de texto (a versao grafica esta em MainFX).
 */
package musicas;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainTexto {

    private static Scanner teclado = new Scanner(System.in);

    // ---------- leitura de dados (so existe na versao de texto) ----------

    public static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return teclado.nextLine().trim();
    }

    public static int lerInt(String pergunta) {
        int valor = 0;
        boolean ok = false;
        while (!ok) {
            try {
                valor = Integer.parseInt(lerTexto(pergunta));
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido, tente de novo.");
            }
        }
        return valor;
    }

    // formato aaaa-mm-dd; se o utilizador carregar so em Enter devolve a data de hoje
    public static LocalDate lerData(String pergunta) {
        LocalDate data = null;
        while (data == null) {
            String s = lerTexto(pergunta + " (aaaa-mm-dd, Enter = hoje): ");
            if (s.equals("")) {
                data = LocalDate.now();
            } else {
                try {
                    data = LocalDate.parse(s);
                } catch (DateTimeParseException e) {
                    System.out.println("Data invalida, tente de novo.");
                }
            }
        }
        return data;
    }

    // ---------- menu ----------

    public static int menu() {
        System.out.println();
        System.out.println("===== AS MINHAS MUSICAS =====");
        System.out.println("1 - Listar musicas");
        System.out.println("2 - Adicionar musica");
        System.out.println("3 - Remover musica");
        System.out.println("4 - Pesquisar por titulo");
        System.out.println("5 - Emprestar musica");
        System.out.println("6 - Devolver musica");
        System.out.println("7 - Listar emprestimos em curso");
        System.out.println("8 - Listar emprestimos atrasados");
        System.out.println("9 - Registar desaparecimento");
        System.out.println("0 - Sair");
        return lerInt("Qual a sua opcao: ");
    }

    public static void mostrarMusicas(ArrayList<Musica> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhuma musica encontrada.");
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i));
        }
    }

    public static void adicionarMusica(Colecao colecao) {
        System.out.println("Formato: 1 - CD   2 - Vinil   3 - Digital");
        int formato = lerInt("Formato: ");
        if (formato < 1 || formato > 3) {
            System.out.println("Formato invalido.");
            return;
        }
        String titulo = lerTexto("Titulo: ");
        String artista = lerTexto("Artista: ");
        String album = lerTexto("Album: ");
        int duracao = lerInt("Duracao (em segundos): ");
        LocalDate data = lerData("Data de aquisicao");
        String local = lerTexto("Localizacao (ex.: prateleira 2): ");
        System.out.println("Categorias existentes: " + colecao.getCategorias());
        Categoria cat = new Categoria(lerTexto("Categoria: "));

        Musica m;
        if (formato == 1) {
            m = new MusicaCD(titulo, artista, album, duracao, data, local, cat, lerTexto("Editora: "));
        } else if (formato == 2) {
            m = new MusicaVinil(titulo, artista, album, duracao, data, local, cat, lerInt("Rotacoes (rpm): "));
        } else {
            m = new MusicaDigital(titulo, artista, album, duracao, data, local, cat, lerTexto("Formato do ficheiro (mp3, flac...): "));
        }
        int id = colecao.adicionarMusica(m);
        System.out.println("Musica adicionada com o id " + id);
    }

    public static void main(String[] args) {
        Colecao colecao = Ficheiros.carregar();
        int opcao;
        do {
            opcao = menu();
            try {
                switch (opcao) {
                case 1:
                    mostrarMusicas(colecao.getMusicas());
                    break;
                case 2:
                    adicionarMusica(colecao);
                    Ficheiros.guardar(colecao);
                    break;
                case 3:
                    colecao.removerMusica(lerInt("Id da musica a remover: "));
                    Ficheiros.guardar(colecao);
                    System.out.println("Musica removida.");
                    break;
                case 4:
                    mostrarMusicas(colecao.procurarPorTitulo(lerTexto("Titulo (ou parte): ")));
                    break;
                case 5:
                    int idEmp = lerInt("Id da musica a emprestar: ");
                    Pessoa p = new Pessoa(lerTexto("Nome da pessoa: "), lerTexto("Contacto: "));
                    LocalDate prevista = lerData("Data prevista de devolucao");
                    colecao.emprestar(idEmp, p, prevista);
                    Ficheiros.guardar(colecao);
                    System.out.println("Emprestimo registado.");
                    break;
                case 6:
                    colecao.devolver(lerInt("Id da musica devolvida: "), lerData("Data de devolucao"));
                    Ficheiros.guardar(colecao);
                    System.out.println("Devolucao registada.");
                    break;
                case 7:
                    System.out.println(colecao.getGestor().listarAtivos());
                    break;
                case 8:
                    System.out.println(colecao.getGestor().listarAtrasados());
                    break;
                case 9:
                    colecao.marcarDesaparecida(lerInt("Id da musica desaparecida: "));
                    Ficheiros.guardar(colecao);
                    System.out.println("Desaparecimento registado.");
                    break;
                case 0:
                    System.out.println("Ate a proxima!");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                }
            } catch (MusicaNaoExisteException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (MusicaJaEmprestadaException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (MusicaDesaparecidaException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (EmprestimoNaoExisteException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (DataInvalidaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }
}
