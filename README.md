# Trabalho Prático POO 2026/2027 — As minhas músicas

Grupo **G99** · UBI · Entrega até **8 de dezembro, 24h** (ZIP no Moodle, chamado `G99`) · Defesa na 1.ª semana de janeiro.

Aplicação *standalone* para gerir uma coleção de músicas: o que temos, características, localização,
categorias, empréstimos a amigos, aquisições e desaparecimentos.

## Requisitos do enunciado (checklist)

- [ ] Persistência com objetos `File` e `ObjectStreams`
- [ ] Datas com `LocalDate`
- [ ] Conhecer os itens, as suas características e a localização
- [ ] Classificar em categorias e pesquisar / visualizar
- [ ] Gerir empréstimos a amigos
- [ ] Registar aquisições e desaparecimentos
- [ ] Interface gráfica JavaFX + Scene Builder (só texto = máx. 4.0)
- [ ] Comentário com os nomes de **todos** os elementos no início do ficheiro com o `main`
- [ ] Todos os elementos com o trabalho a funcionar no seu portátil

## Proposta de classes (pacote `musicas`)

| Classe | O que guarda / faz | Matéria |
|---|---|---|
| `Musica` (abstrata) | id, título, artista, álbum, duração, data de aquisição (`LocalDate`), localização, categoria, desaparecida | T05, T08 |
| `MusicaCD`, `MusicaVinil`, `MusicaDigital` | o que depende do formato (editora, rpm, formato do ficheiro, ...) | T05, T06, FP9 |
| `Categoria` | nome | FP8 |
| `Pessoa` | nome, contacto (a quem se empresta) | FP11 ex. 8 |
| `Emprestimo` | música, pessoa, data do empréstimo, data prevista, data de devolução | FP11 ex. 9 |
| `GestorEmprestimos` | listas de pessoas e empréstimos; emprestar, devolver, atrasados | FP7, FP8 |
| `Colecao` | **contentor de tudo** (músicas, categorias, gestor); é o objeto que se grava no ficheiro | T09, FP11 |
| `Ficheiros` | guardar / carregar a `Colecao` | T09, FP11 |
| `...Exception` | exceções próprias (música inexistente, já emprestada, data inválida, ...) | T07, FP10 |
| `MainTexto` | menu em texto (plano B) | FP11 (`GerirLivros`) |
| `MainFX`, `*.fxml`, `*Controller` | interface gráfica | **explorar** |

Todas as classes do modelo implementam `Serializable`, com `toString`, `equals` e `clone` (FP8, FP9, FP11).

**Regra de ouro:** as classes do modelo e a `Colecao` **nunca** leem do teclado nem escrevem no ecrã.
Recebem os dados por parâmetro e devolvem o resultado. Assim o menu de texto e a interface gráfica usam a mesma lógica
(ao contrário do `FuncLivros` da FP11, que lê com `Ler` dentro do método).

## Divisão do trabalho

| Elemento | Parte |
|---|---|
| 1 | `Musica`, `MusicaCD`, `MusicaVinil`, `MusicaDigital`, `Categoria` |
| 2 | `Pessoa`, `Emprestimo`, `GestorEmprestimos`, exceções |
| 3 | `Colecao`, `Ficheiros`, `MainTexto` |
| 4 | Interface gráfica JavaFX (`MainFX`, `*.fxml`, `*Controller`) |

Cada um mexe só nos seus ficheiros. Se precisares de um método noutro ficheiro, pede a quem o tem.
**Todos** têm de perceber o código de todos: na defesa avalia-se o que cada um consegue alterar e acrescentar.

## Ordem de trabalho

1. **30 nov – 1 dez:** decidir em grupo os atributos e as **assinaturas dos métodos públicos** de `Colecao` e `GestorEmprestimos` (o elemento 4 precisa delas). Instalar JavaFX e Scene Builder em todos os portáteis.
2. **2 – 4 dez:** cada um faz a sua parte e testa-a com um `main` de teste.
3. **5 – 6 dez:** juntar tudo; ligar a interface gráfica à `Colecao`.
4. **7 dez:** testes, correções, nomes no comentário do `main`, ZIP `G99`.
5. **8 dez:** submeter no Moodle antes das 24h.

## Abrir no Eclipse

1. `git clone` do repositório.
2. **File → New → Java Project** → desmarcar *Use default location* → escolher a pasta clonada.
   **Desmarcar** *Create module-info.java*. `src` é a pasta de código.
3. **Project → Properties → Resource → Text file encoding → UTF-8**.
4. **JavaFX** (uma vez por computador):
   - **Window → Preferences → Java → Build Path → User Libraries → New** → nome `JavaFX` → *Add External JARs* → todos os `.jar` da pasta `lib` do JavaFX SDK.
   - No projeto: **Build Path → Add Libraries → User Library → JavaFX**.
   - Em **Run Configurations → Arguments → VM arguments** da classe `MainFX`:
     ```
     --module-path "C:\caminho\para\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml
     ```
5. Os `.fxml` abrem-se no **Scene Builder** e ficam na mesma pasta que os controllers.

## Trabalhar em grupo (git)

- `git pull` **antes** de começar a trabalhar.
- Uma branch por pessoa (`git checkout -b nome`); juntar à `main` quando a parte funcionar.
- Não fazer *commit* de `bin/` nem de ficheiros de dados (`.gitignore`).

## Funcionalidades extra (ideias, o grupo decide)

Editar músicas e pessoas · filtrar por categoria e formato · ordenar · estatísticas (total, duração, por categoria) ·
histórico de empréstimos de uma música · empréstimos atrasados · gestão de categorias.
