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
import javafx.stage.Stage;

public class FormularioEmprestimoController implements Initializable {

    @FXML
    private ComboBox<String> musicaCombo;
    @FXML
    private ComboBox<String> pessoaCombo;
    @FXML
    private DatePicker dataEmprestimoPicker;
    @FXML
    private DatePicker dataPrevistaPicker;
    @FXML
    private Button cancelarButton;

    // musicas que se podem escolher (a posicao na lista e a posicao na ComboBox)
    private ArrayList<Musica> disponiveis;
    // amigos que se podem escolher (a posicao na lista e a posicao na ComboBox)
    private ArrayList<Pessoa> amigos;

    public void initialize(URL url, ResourceBundle rb) {
        disponiveis = MainFX.colecao.listarDisponiveis();
        for (int i = 0; i < disponiveis.size(); i++) {
            Musica m = disponiveis.get(i);
            musicaCombo.getItems().add(m.getTitulo() + " - " + m.getArtista());
        }
        amigos = MainFX.colecao.getPessoas();
        for (int i = 0; i < amigos.size(); i++) {
            pessoaCombo.getItems().add(amigos.get(i).getNome());
        }
        dataEmprestimoPicker.setValue(LocalDate.now());
        dataPrevistaPicker.setValue(LocalDate.now());
    }

    @FXML
    private void guardar() {
        int posicao = musicaCombo.getSelectionModel().getSelectedIndex();
        int posicaoPessoa = pessoaCombo.getSelectionModel().getSelectedIndex();
        LocalDate dataEmprestimo = dataEmprestimoPicker.getValue();
        LocalDate dataPrevista = dataPrevistaPicker.getValue();

        if (posicao < 0 || posicaoPessoa < 0 || dataEmprestimo == null || dataPrevista == null) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos",
                    "Escolhe a música, o amigo e as datas.");
            return;
        }
        try {
            MainFX.colecao.registarEmprestimo(disponiveis.get(posicao), amigos.get(posicaoPessoa), dataEmprestimo, dataPrevista);
            MainFX.guardar();
            fecharJanela();
        } catch (MusicaNaoExisteException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Empréstimo", e.getMessage());
        } catch (PessoaNaoExisteException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Empréstimo", e.getMessage());
        } catch (MusicaDesaparecidaException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Empréstimo", e.getMessage());
        } catch (MusicaJaEmprestadaException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Empréstimo", e.getMessage());
        } catch (DataInvalidaException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Empréstimo", e.getMessage());
        }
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
