package musicas;

import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Janela (modal) para adicionar uma musica.
 * O ultimo campo muda conforme o formato: editora (CD), rpm (Vinil) ou
 * formato do ficheiro (Digital).
 */
public class FormularioController {

    @FXML private ComboBox<String> cbFormato;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtArtista;
    @FXML private TextField txtAlbum;
    @FXML private TextField txtDuracao;
    @FXML private DatePicker dpData;
    @FXML private TextField txtLocalizacao;
    @FXML private ComboBox<String> cbCategoria;
    @FXML private Label lblExtra;
    @FXML private TextField txtExtra;

    // Chamado automaticamente depois de o ficheiro .fxml ser carregado
    @FXML
    public void initialize() {
        cbFormato.getItems().addAll("CD", "Vinil", "Digital");
        cbFormato.getSelectionModel().selectFirst();
        cbFormato.setOnAction(e -> atualizarCampoExtra());

        for (int i = 0; i < MainFX.colecao.getCategorias().size(); i++) {
            cbCategoria.getItems().add(MainFX.colecao.getCategorias().get(i).getNome());
        }
        cbCategoria.getSelectionModel().selectFirst();

        dpData.setValue(LocalDate.now());
    }

    private void atualizarCampoExtra() {
        String formato = cbFormato.getValue();
        if (formato.equals("CD")) {
            lblExtra.setText("Editora");
        } else if (formato.equals("Vinil")) {
            lblExtra.setText("Rotações (rpm)");
        } else {
            lblExtra.setText("Formato do ficheiro");
        }
        txtExtra.setText("");
    }

    @FXML
    private void onGuardar() {
        try {
            String titulo = txtTitulo.getText().trim();
            String artista = txtArtista.getText().trim();
            if (titulo.equals("") || artista.equals("")) {
                alerta("Preencha o título e o artista.");
                return;
            }
            int duracao = Integer.parseInt(txtDuracao.getText().trim());
            LocalDate data = dpData.getValue();
            if (data == null) {
                alerta("Escolha a data de aquisição.");
                return;
            }
            if (data.isAfter(LocalDate.now())) {
                throw new DataInvalidaException("A data de aquisição não pode ser no futuro.");
            }
            String album = txtAlbum.getText().trim();
            String local = txtLocalizacao.getText().trim();
            String nomeCategoria = cbCategoria.getEditor().getText().trim();
            if (nomeCategoria.equals("")) {
                alerta("Indique a categoria.");
                return;
            }
            Categoria categoria = new Categoria(nomeCategoria);
            String extra = txtExtra.getText().trim();

            Musica m;
            String formato = cbFormato.getValue();
            if (formato.equals("CD")) {
                m = new MusicaCD(titulo, artista, album, duracao, data, local, categoria, extra);
            } else if (formato.equals("Vinil")) {
                m = new MusicaVinil(titulo, artista, album, duracao, data, local, categoria, Integer.parseInt(extra));
            } else {
                m = new MusicaDigital(titulo, artista, album, duracao, data, local, categoria, extra);
            }

            MainFX.colecao.adicionarMusica(m);
            Ficheiros.guardar(MainFX.colecao);
            fechar();
        } catch (NumberFormatException e) {
            alerta("A duração (e as rotações, no vinil) têm de ser números inteiros.");
        } catch (DataInvalidaException e) {
            alerta(e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        fechar();
    }

    private void fechar() {
        Stage janela = (Stage) txtTitulo.getScene().getWindow();
        janela.close();
    }

    private void alerta(String mensagem) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setHeaderText(null);
        a.setContentText(mensagem);
        a.showAndWait();
    }
}
