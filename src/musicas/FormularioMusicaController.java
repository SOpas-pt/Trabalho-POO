package musicas;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Formulario usado para adicionar e para editar uma musica.
 * Se musica == null esta a adicionar; senao esta a editar essa musica.
 */
public class FormularioMusicaController implements Initializable {

    @FXML
    private Label tituloLabel;
    @FXML
    private ComboBox<String> formatoCombo;
    @FXML
    private TextField tituloField;
    @FXML
    private TextField artistaField;
    @FXML
    private TextField albumField;
    @FXML
    private TextField duracaoField;
    @FXML
    private TextField categoriaField;
    @FXML
    private TextField localizacaoField;
    @FXML
    private DatePicker dataPicker;
    @FXML
    private Label extraLabel;
    @FXML
    private TextField extraField;
    @FXML
    private Button cancelarButton;

    private Musica musica = null;

    public void initialize(URL url, ResourceBundle rb) {
        formatoCombo.getItems().add("CD");
        formatoCombo.getItems().add("Digital");
        formatoCombo.setValue("CD");
        dataPicker.setValue(LocalDate.now());
        mudouFormato();
    }

    // chamado por BibliotecaController depois de carregar o formulario
    public void setMusica(Musica m) {
        musica = m;
        if (m != null) {
            tituloLabel.setText("Editar música");
            formatoCombo.setValue(m.getFormato());
            formatoCombo.setDisable(true); // nao se muda o formato de uma musica existente
            tituloField.setText(m.getTitulo());
            artistaField.setText(m.getArtista());
            albumField.setText(m.getAlbum());
            duracaoField.setText(m.getDuracaoFormatada());
            categoriaField.setText(m.getCategoria());
            localizacaoField.setText(m.getLocalizacao());
            dataPicker.setValue(m.getDataAquisicao());
            if (m instanceof MusicaCD) {
                extraField.setText(((MusicaCD) m).getEditora());
            } else if (m instanceof MusicaDigital) {
                extraField.setText(((MusicaDigital) m).getFormatoFicheiro());
            }
            mudouFormato();
        }
    }

    // muda o texto do ultimo campo conforme o formato
    @FXML
    private void mudouFormato() {
        if ("CD".equals(formatoCombo.getValue())) {
            extraLabel.setText("Editora");
        } else {
            extraLabel.setText("Formato do ficheiro (mp3, flac, ...)");
        }
    }

    // coloca os dados do formulario numa musica
    private void preencher(Musica m, String titulo, String artista, String album, int duracao,
            String categoria, String localizacao, LocalDate data, String extra) {
        m.setTitulo(titulo);
        m.setArtista(artista);
        m.setAlbum(album);
        m.setDuracao(duracao);
        m.setCategoria(categoria);
        m.setLocalizacao(localizacao);
        m.setDataAquisicao(data);
        if (m instanceof MusicaCD) {
            ((MusicaCD) m).setEditora(extra);
        } else if (m instanceof MusicaDigital) {
            ((MusicaDigital) m).setFormatoFicheiro(extra);
        }
    }

    @FXML
    private void guardar() {
        String titulo = tituloField.getText().trim();
        String artista = artistaField.getText().trim();
        String album = albumField.getText().trim();
        String categoria = categoriaField.getText().trim();
        String localizacao = localizacaoField.getText().trim();
        String extra = extraField.getText().trim();
        LocalDate data = dataPicker.getValue();

        if (titulo.isEmpty() || artista.isEmpty() || album.isEmpty() || data == null) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos",
                    "Preenche o título, o artista, o álbum e a data de aquisição.");
            return;
        }
        int duracao = lerDuracao(duracaoField.getText().trim());
        if (duracao < 0) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Duração inválida",
                    "Escreve a duração no formato mm:ss (por exemplo 03:45).");
            return;
        }

        if (musica == null) {
            Musica nova;
            if ("CD".equals(formatoCombo.getValue())) {
                nova = new MusicaCD(titulo, artista, album, duracao, categoria, localizacao, data, extra);
            } else {
                nova = new MusicaDigital(titulo, artista, album, duracao, categoria, localizacao, data, extra);
            }
            try {
                MainFX.colecao.adicionarMusica(nova);
            } catch (MusicaJaExisteException e) {
                MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Música repetida", e.getMessage());
                return;
            }
        } else {
            // antes de alterar, ver se a musica editada nao fica igual a outra
            Musica teste;
            if (musica instanceof MusicaCD) {
                teste = new MusicaCD();
            } else {
                teste = new MusicaDigital();
            }
            preencher(teste, titulo, artista, album, duracao, categoria, localizacao, data, extra);
            ArrayList<Musica> todas = MainFX.colecao.getMusicas();
            for (int i = 0; i < todas.size(); i++) {
                if (todas.get(i) != musica && todas.get(i).equals(teste)) {
                    MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Música repetida",
                            "Já existe outra música igual a esta na coleção.");
                    return;
                }
            }
            preencher(musica, titulo, artista, album, duracao, categoria, localizacao, data, extra);
        }
        MainFX.guardar();
        fecharJanela();
    }

    // converte "mm:ss" em segundos; devolve -1 se estiver mal escrito
    private int lerDuracao(String texto) {
        int segundos = -1;
        int pos = texto.indexOf(":");
        if (pos > 0) {
            try {
                int min = Integer.parseInt(texto.substring(0, pos).trim());
                int seg = Integer.parseInt(texto.substring(pos + 1).trim());
                if (min >= 0 && seg >= 0 && seg < 60) {
                    segundos = min * 60 + seg;
                }
            } catch (NumberFormatException e) {
                segundos = -1;
            }
        }
        return segundos;
    }

    @FXML
    private void cancelar() {
        fecharJanela();
    }

    private void fecharJanela() {
        Stage janela = (Stage) cancelarButton.getScene().getWindow();
        janela.close();
    }
}
