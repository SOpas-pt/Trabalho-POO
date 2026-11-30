# Trabalho Prático POO 2026/2027 — As minhas músicas

Grupo **G99** · UBI · Entrega até **8 de dezembro, 24h** (ZIP no Moodle, com o nome `G99`).

Aplicação *standalone* para gerir uma coleção de músicas (CD, vinil e digitais):
categorias, localização, empréstimos a amigos, aquisições e desaparecimentos.
Os dados ficam gravados em `musicas.dat` (`File` + `ObjectStreams`) e as datas usam `LocalDate`.

## Estrutura (`src/musicas`)

| Ficheiro | O que é |
|---|---|
| `Musica` (abstrata), `MusicaCD`, `MusicaVinil`, `MusicaDigital` | Hierarquia de músicas (herança) |
| `Categoria`, `Pessoa`, `Emprestimo` | Classes do modelo |
| `GestorEmprestimos` | Pessoas e empréstimos (emprestar, devolver, atrasados) |
| `Colecao` | **Contentor de tudo** (músicas, categorias, gestor). É o objeto que se grava no ficheiro |
| `Ficheiros` | `guardar` / `carregar` a `Colecao` |
| `*Exception` | Exceções próprias (música inexistente, já emprestada, data inválida, ...) |
| `MainTexto` | Menu em texto (plano B, vale até 4.0) |
| `MainFX`, `Home.fxml`, `Formulario.fxml`, `*Controller` | Interface gráfica JavaFX |

**Regra importante:** `Colecao`, `GestorEmprestimos` e as classes do modelo **nunca** leem do teclado nem escrevem no ecrã.
Recebem os dados por parâmetro e devolvem o resultado. Assim servem o menu de texto **e** a interface gráfica.

## Divisão do trabalho

| Elemento | Ficheiros |
|---|---|
| 1 | `Musica`, `MusicaCD`, `MusicaVinil`, `MusicaDigital`, `Categoria` |
| 2 | `Pessoa`, `Emprestimo`, `GestorEmprestimos`, exceções |
| 3 | `Colecao`, `Ficheiros`, `MainTexto` |
| 4 | `MainFX`, `*.fxml`, `*Controller` (interface gráfica) |

Cada um mexe só nos seus ficheiros. Se precisares de um método novo noutro ficheiro, pede a quem o tem.

## O que já está feito
- Modelo completo (construtores, getters/setters, `toString`, `equals`, `clone`).
- Adicionar / remover / pesquisar músicas, categorias, empréstimos, devoluções, atrasos, desaparecimentos.
- Gravar e ler tudo do ficheiro (as referências entre objetos mantêm-se).
- Menu de texto completo.
- JavaFX: janela com tabela, pesquisa, adicionar (formulário), eliminar e registar desaparecimento.

## O que falta fazer (ideias)
- [ ] **Editar** uma música / pessoa.
- [ ] **Ecrã de empréstimos** na interface gráfica: emprestar, devolver, listar em curso e atrasados (a lógica já existe em `Colecao`/`GestorEmprestimos`).
- [ ] Filtrar por categoria / formato e ordenar na tabela.
- [ ] Estatísticas (total de músicas, duração total, por categoria).
- [ ] Gestão de categorias e de pessoas.
- [ ] Preencher os nomes do grupo no comentário de `MainTexto` e `MainFX`.

## Abrir no Eclipse

1. `git clone` do repositório (ou descarregar o ZIP) para uma pasta.
2. **File → New → Java Project** → desmarcar *Use default location* → escolher a pasta do projeto.
   **Desmarcar** *Create module-info.java*. Confirmar que `src` é a pasta de código.
3. **Project → Properties → Resource → Text file encoding → UTF-8** (o código tem acentos).
4. **JavaFX** (uma vez por computador):
   - Descarregar o *JavaFX SDK* e o *Scene Builder* (Gluon).
   - **Window → Preferences → Java → Build Path → User Libraries → New** → nome **`JavaFX`** → *Add External JARs* → todos os `.jar` da pasta `lib` do SDK.
   - No projeto: **Build Path → Add Libraries → User Library → JavaFX**.
5. **Executar o menu de texto:** botão direito em `MainTexto.java` → *Run As → Java Application*.
6. **Executar a interface gráfica:** botão direito em `MainFX.java` → *Run As → Run Configurations → Arguments → VM arguments*:
   ```
   --module-path "C:\caminho\para\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml
   ```
7. Os `.fxml` abrem-se no **Scene Builder** (aplicação à parte). Têm de ficar na mesma pasta que os controllers (`src/musicas`).

Os avisos amarelos sobre `serialVersionUID` podem ser ignorados.

## Trabalhar em grupo (git)
- `git pull` **antes** de começar a trabalhar.
- Uma branch por pessoa (`git checkout -b nome`); juntar à `main` quando a parte funcionar.
- Não fazer *commit* de `bin/` nem de `musicas.dat` (já estão no `.gitignore`).

## Entrega
- ZIP com o código fonte, chamado `G99`.
- Nomes de todos os elementos no comentário inicial do ficheiro com o `main`.
- Na defesa, todos levam o trabalho a funcionar no seu computador.
