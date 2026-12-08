package musicas;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * Lista de amigos a quem se podem emprestar musicas.
 */
public class AmigosController implements Initializable {

    @FXML
    private TableView<Pessoa> tabela;
    @FXML
    private TableColumn<Pessoa, String> colNome;
    @FXML
    private TableColumn<Pessoa, String> colContacto;
    @FXML
    private TextField nomeField;
    @FXML
    private TextField contactoField;
    @FXML
    private Button fecharButton;

    public void initialize(URL url, ResourceBundle rb) {
        colNome.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("nome"));
        colContacto.setCellValueFactory(new PropertyValueFactory<Pessoa, String>("contacto"));
        atualizar();
    }

    private void atualizar() {
        tabela.setItems(FXCollections.observableArrayList(MainFX.colecao.getPessoas()));
        tabela.refresh();
    }

    @FXML
    private void adicionarAmigo() {
        String nome = nomeField.getText().trim();
        String contacto = contactoField.getText().trim();
        if (nome.isEmpty()) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Escreve o nome do amigo.");
            return;
        }
        try {
            MainFX.colecao.adicionarPessoa(new Pessoa(nome, contacto));
            MainFX.guardar();
            nomeField.setText("");
            contactoField.setText("");
            atualizar();
        } catch (PessoaJaExisteException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Amigo repetido", e.getMessage());
        }
    }

    @FXML
    private void removerAmigo() {
        Pessoa p = tabela.getSelectionModel().getSelectedItem();
        if (p == null) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Remover amigo", "Seleciona primeiro um amigo na tabela.");
            return;
        }
        try {
            MainFX.colecao.removerPessoa(p);
            MainFX.guardar();
            atualizar();
        } catch (PessoaNaoExisteException e) {
            MainFX.mostrarAlerta(Alert.AlertType.ERROR, "Erro", e.getMessage());
        } catch (PessoaTemEmprestimosException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Remover amigo", e.getMessage());
        }
    }

    @FXML
    private void fechar() {
        Stage janela = (Stage) fecharButton.getScene().getWindow();
        janela.close();
    }
}
