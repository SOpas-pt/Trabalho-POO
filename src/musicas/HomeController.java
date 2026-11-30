package musicas;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Ecra principal: lista as musicas numa tabela.
 * Toda a logica esta na Colecao; este controller so liga os botoes a ela.
 */
public class HomeController implements Initializable {

    @FXML private TextField txtPesquisa;
    @FXML private TableView<Musica> tabela;
    @FXML private TableColumn<Musica, Integer> colId;
    @FXML private TableColumn<Musica, String> colTitulo;
    @FXML private TableColumn<Musica, String> colArtista;
    @FXML private TableColumn<Musica, String> colFormato;
    @FXML private TableColumn<Musica, String> colCategoria;
    @FXML private TableColumn<Musica, String> colData;
    @FXML private TableColumn<Musica, String> colEstado;
    @FXML private Label lblTotal;

    // Chamado automaticamente depois de o ficheiro .fxml ser carregado
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarColunas();
        mostrar(MainFX.colecao.getMusicas());
    }

    private void configurarColunas() {
        colId.setCellValueFactory(c -> new SimpleObjectProperty<Integer>(c.getValue().getId()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colArtista.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getArtista()));
        colFormato.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFormato()));
        colCategoria.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategoria().getNome()));
        colData.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDataAquisicao().toString()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(estadoDe(c.getValue())));
    }

    private String estadoDe(Musica m) {
        if (m.isDesaparecida()) {
            return "Desaparecida";
        }
        Emprestimo e = MainFX.colecao.getGestor().getEmprestimoAtivo(m);
        if (e != null) {
            String s = "Emprestada a " + e.getPessoa().getNome();
            if (e.isAtrasado()) {
                s = s + " (atrasada)";
            }
            return s;
        }
        return "Disponível";
    }

    // Mostra uma lista de musicas na tabela
    private void mostrar(ArrayList<Musica> lista) {
        tabela.setItems(FXCollections.observableArrayList(lista));
        lblTotal.setText(lista.size() + " música(s)");
    }

    private void recarregar() {
        mostrar(MainFX.colecao.getMusicas());
    }

    @FXML
    private void onPesquisar() {
        String texto = txtPesquisa.getText().trim();
        ArrayList<Musica> resultado = MainFX.colecao.procurarPorTitulo(texto);
        ArrayList<Musica> porArtista = MainFX.colecao.procurarPorArtista(texto);
        for (int i = 0; i < porArtista.size(); i++) {
            if (!resultado.contains(porArtista.get(i))) {
                resultado.add(porArtista.get(i));
            }
        }
        mostrar(resultado);
    }

    @FXML
    private void onLimpar() {
        txtPesquisa.setText("");
        recarregar();
    }

    @FXML
    private void onAdicionar() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Formulario.fxml"));
            Parent root = loader.load();
            Stage janela = new Stage();
            janela.setTitle("Adicionar música");
            janela.setScene(new Scene(root));
            janela.initModality(Modality.APPLICATION_MODAL); // bloqueia a janela principal
            janela.showAndWait();
            recarregar();
        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Erro ao abrir o formulário: " + e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        Musica m = tabela.getSelectionModel().getSelectedItem();
        if (m == null) {
            alerta(Alert.AlertType.WARNING, "Selecione uma música na tabela.");
            return;
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION);
        confirmar.setHeaderText(null);
        confirmar.setContentText("Eliminar \"" + m.getTitulo() + "\"?");
        Optional<ButtonType> resposta = confirmar.showAndWait();
        if (resposta.isPresent() && resposta.get() == ButtonType.OK) {
            try {
                MainFX.colecao.removerMusica(m.getId());
                Ficheiros.guardar(MainFX.colecao);
                recarregar();
            } catch (MusicaNaoExisteException e) {
                alerta(Alert.AlertType.ERROR, e.getMessage());
            } catch (MusicaJaEmprestadaException e) {
                alerta(Alert.AlertType.WARNING, e.getMessage());
            }
        }
    }

    @FXML
    private void onDesaparecida() {
        Musica m = tabela.getSelectionModel().getSelectedItem();
        if (m == null) {
            alerta(Alert.AlertType.WARNING, "Selecione uma música na tabela.");
            return;
        }
        try {
            MainFX.colecao.marcarDesaparecida(m.getId());
            Ficheiros.guardar(MainFX.colecao);
            recarregar();
        } catch (MusicaNaoExisteException e) {
            alerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    // TODO (elemento 4): ecra de emprestimos - emprestar, devolver e listar atrasados.
    // Usar MainFX.colecao.emprestar(...), devolver(...) e getGestor().listarAtrasados().

    private void alerta(Alert.AlertType tipo, String mensagem) {
        Alert a = new Alert(tipo);
        a.setHeaderText(null);
        a.setContentText(mensagem);
        a.showAndWait();
    }
}
