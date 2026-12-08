package musicas;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class BibliotecaController implements Initializable {

    private static final String TODAS = "Todas as categorias";

    @FXML
    private TableView<Musica> tabela;
    @FXML
    private TableColumn<Musica, String> colTitulo;
    @FXML
    private TableColumn<Musica, String> colArtista;
    @FXML
    private TableColumn<Musica, String> colAlbum;
    @FXML
    private TableColumn<Musica, String> colDuracao;
    @FXML
    private TableColumn<Musica, String> colCategoria;
    @FXML
    private TableColumn<Musica, String> colFormato;
    @FXML
    private TableColumn<Musica, String> colLocalizacao;
    @FXML
    private TableColumn<Musica, String> colEstado;
    @FXML
    private TextField pesquisaField;
    @FXML
    private ComboBox<String> categoriaCombo;

    // chamado quando a janela abre: liga as colunas aos getters da Musica
    public void initialize(URL url, ResourceBundle rb) {
        colTitulo.setCellValueFactory(new PropertyValueFactory<Musica, String>("titulo"));
        colArtista.setCellValueFactory(new PropertyValueFactory<Musica, String>("artista"));
        colAlbum.setCellValueFactory(new PropertyValueFactory<Musica, String>("album"));
        colDuracao.setCellValueFactory(new PropertyValueFactory<Musica, String>("duracaoFormatada"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<Musica, String>("categoria"));
        colFormato.setCellValueFactory(new PropertyValueFactory<Musica, String>("formato"));
        colLocalizacao.setCellValueFactory(new PropertyValueFactory<Musica, String>("localizacao"));
        colEstado.setCellValueFactory(new PropertyValueFactory<Musica, String>("estado"));
        atualizar();
    }

    // volta a carregar as categorias e a tabela
    private void atualizar() {
        String escolhida = categoriaCombo.getValue();
        categoriaCombo.getItems().clear();
        categoriaCombo.getItems().add(TODAS);
        categoriaCombo.getItems().addAll(MainFX.colecao.getCategorias());
        if (escolhida != null && categoriaCombo.getItems().contains(escolhida)) {
            categoriaCombo.setValue(escolhida);
        } else {
            categoriaCombo.setValue(TODAS);
        }
        atualizarTabela();
    }

    // mostra as musicas que correspondem ao texto e a categoria escolhida
    private void atualizarTabela() {
        ArrayList<Musica> lista = MainFX.colecao.pesquisar(pesquisaField.getText().trim());
        String categoria = categoriaCombo.getValue();
        if (categoria != null && !categoria.equals(TODAS)) {
            ArrayList<Musica> filtradas = new ArrayList<Musica>();
            for (int i = 0; i < lista.size(); i++) {
                Musica m = lista.get(i);
                if (Auxiliar.iguaisSemMaiusculas(m.getCategoria(), categoria)) {
                    filtradas.add(m);
                }
            }
            lista = filtradas;
        }
        tabela.setItems(FXCollections.observableArrayList(lista));
        tabela.refresh();
    }

    @FXML
    private void pesquisar() {
        atualizarTabela();
    }

    @FXML
    private void abrirFormularioAdicionar() {
        abrirFormulario(null);
    }

    @FXML
    private void abrirFormularioEditar() {
        Musica m = tabela.getSelectionModel().getSelectedItem();
        if (m == null) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Editar música", "Seleciona primeiro uma música na tabela.");
        } else {
            abrirFormulario(m);
        }
    }

    // m == null: adicionar musica nova; m != null: editar essa musica
    private void abrirFormulario(Musica m) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("formulario-musica.fxml"));
            Parent root = loader.load();
            FormularioMusicaController controlador = loader.getController();
            controlador.setMusica(m);

            Stage janela = new Stage();
            if (m == null) {
                janela.setTitle("Adicionar música");
            } else {
                janela.setTitle("Editar música");
            }
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(new Scene(root));
            janela.showAndWait();
            atualizar();
        } catch (IOException e) {
            MainFX.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir a janela: " + e.getMessage());
        }
    }

    @FXML
    private void eliminarMusica() {
        Musica m = tabela.getSelectionModel().getSelectedItem();
        if (m == null) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Eliminar música", "Seleciona primeiro uma música na tabela.");
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Eliminar música");
        alerta.setHeaderText("Tens a certeza?");
        alerta.setContentText("Pretendes eliminar \"" + m.getTitulo() + "\" da tua biblioteca?");
        Optional<ButtonType> resposta = alerta.showAndWait();
        if (resposta.isPresent() && resposta.get() == ButtonType.OK) {
            try {
                MainFX.colecao.removerMusica(m);
                MainFX.guardar();
                atualizar();
            } catch (MusicaNaoExisteException e) {
                MainFX.mostrarAlerta(Alert.AlertType.ERROR, "Erro", e.getMessage());
            }
        }
    }

    // se estiver desaparecida passa a encontrada e vice-versa
    @FXML
    private void alterarDesaparecida() {
        Musica m = tabela.getSelectionModel().getSelectedItem();
        if (m == null) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Desaparecida", "Seleciona primeiro uma música na tabela.");
            return;
        }
        try {
            if (m.isDesaparecida()) {
                MainFX.colecao.marcarEncontrada(m);
            } else {
                MainFX.colecao.marcarDesaparecida(m);
            }
            MainFX.guardar();
            atualizar();
        } catch (MusicaNaoExisteException e) {
            MainFX.mostrarAlerta(Alert.AlertType.ERROR, "Erro", e.getMessage());
        }
    }

    @FXML
    private void abrirEmprestimos() {
        abrirJanela("emprestimos.fxml", "Gestão de empréstimos");
    }

    @FXML
    private void abrirAmigos() {
        abrirJanela("amigos.fxml", "Os meus amigos");
    }

    @FXML
    private void abrirEstatisticas() {
        abrirJanela("estatisticas.fxml", "Estatísticas");
    }

    // abre uma janela (modal) e, quando fecha, atualiza a biblioteca
    private void abrirJanela(String ficheiro, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ficheiro));
            Parent root = loader.load();

            Stage janela = new Stage();
            janela.setTitle(titulo);
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(new Scene(root));
            janela.showAndWait();
            atualizar(); // o estado das musicas pode ter mudado
        } catch (IOException e) {
            MainFX.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir a janela: " + e.getMessage());
        }
    }
}
