package musicas;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class EmprestimosController implements Initializable {

    @FXML
    private TableView<Emprestimo> tabela;
    @FXML
    private TableColumn<Emprestimo, String> colMusica;
    @FXML
    private TableColumn<Emprestimo, String> colPessoa;
    @FXML
    private TableColumn<Emprestimo, LocalDate> colDataEmprestimo;
    @FXML
    private TableColumn<Emprestimo, LocalDate> colDataPrevista;
    @FXML
    private TableColumn<Emprestimo, LocalDate> colDataDevolucao;
    @FXML
    private TableColumn<Emprestimo, String> colEstado;
    @FXML
    private Button voltarButton;

    public void initialize(URL url, ResourceBundle rb) {
        colMusica.setCellValueFactory(new PropertyValueFactory<Emprestimo, String>("tituloMusica"));
        colPessoa.setCellValueFactory(new PropertyValueFactory<Emprestimo, String>("nomePessoa"));
        colDataEmprestimo.setCellValueFactory(new PropertyValueFactory<Emprestimo, LocalDate>("dataEmprestimo"));
        colDataPrevista.setCellValueFactory(new PropertyValueFactory<Emprestimo, LocalDate>("dataPrevista"));
        colDataDevolucao.setCellValueFactory(new PropertyValueFactory<Emprestimo, LocalDate>("dataDevolucao"));
        colEstado.setCellValueFactory(new PropertyValueFactory<Emprestimo, String>("estado"));
        atualizar();
    }

    private void atualizar() {
        tabela.setItems(FXCollections.observableArrayList(MainFX.colecao.getEmprestimos()));
        tabela.refresh();
    }

    @FXML
    private void abrirFormularioEmprestimo() {
        if (MainFX.colecao.getPessoas().size() == 0) {
            MainFX.mostrarAlerta(Alert.AlertType.INFORMATION, "Registar empréstimo",
                    "Ainda não há amigos. Regista primeiro um amigo no botão \"Amigos\" da biblioteca.");
            return;
        }
        if (MainFX.colecao.listarDisponiveis().size() == 0) {
            MainFX.mostrarAlerta(Alert.AlertType.INFORMATION, "Registar empréstimo",
                    "Não há músicas disponíveis para emprestar.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("formulario-emprestimo.fxml"));
            Parent root = loader.load();

            Stage janela = new Stage();
            janela.setTitle("Registar empréstimo");
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(new Scene(root));
            janela.showAndWait();
            atualizar();
        } catch (IOException e) {
            MainFX.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir a janela: " + e.getMessage());
        }
    }

    // devolucao do emprestimo selecionado na tabela, com a data de hoje
    @FXML
    private void registarDevolucao() {
        Emprestimo e = tabela.getSelectionModel().getSelectedItem();
        if (e == null) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Registar devolução",
                    "Seleciona primeiro um empréstimo na tabela.");
            return;
        }
        if (e.isDevolvido()) {
            MainFX.mostrarAlerta(Alert.AlertType.INFORMATION, "Registar devolução",
                    "Este empréstimo já foi devolvido.");
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Registar devolução");
        alerta.setHeaderText(null);
        alerta.setContentText("\"" + e.getTituloMusica() + "\" foi devolvida por " + e.getNomePessoa() + "?");
        Optional<ButtonType> resposta = alerta.showAndWait();
        if (resposta.isPresent() && resposta.get() == ButtonType.OK) {
            try {
                MainFX.colecao.registarDevolucao(e.getMusica(), LocalDate.now());
                MainFX.guardar();
                atualizar();
            } catch (MusicaNaoExisteException ex) {
                MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Devolução", ex.getMessage());
            } catch (EmprestimoNaoExisteException ex) {
                MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Devolução", ex.getMessage());
            } catch (DataInvalidaException ex) {
                MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Devolução", ex.getMessage());
            }
        }
    }

    @FXML
    private void voltar() {
        Stage janela = (Stage) voltarButton.getScene().getWindow();
        janela.close();
    }
}
