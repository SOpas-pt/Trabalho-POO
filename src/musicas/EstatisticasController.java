package musicas;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * Estatisticas: filtro por datas de aquisicao, cartoes com numeros, dois graficos,
 * a tabela das musicas do periodo e o resumo em texto (vem da Colecao).
 */
public class EstatisticasController implements Initializable {

    @FXML
    private DatePicker inicioPicker;
    @FXML
    private DatePicker fimPicker;
    @FXML
    private Label totalLabel;
    @FXML
    private Label duracaoLabel;
    @FXML
    private Label emprestadasLabel;
    @FXML
    private PieChart categoriasChart;
    @FXML
    private BarChart<String, Number> formatosChart;
    @FXML
    private TableView<Musica> tabela;
    @FXML
    private TableColumn<Musica, String> colTitulo;
    @FXML
    private TableColumn<Musica, String> colArtista;
    @FXML
    private TableColumn<Musica, String> colCategoria;
    @FXML
    private TableColumn<Musica, String> colFormato;
    @FXML
    private TableColumn<Musica, String> colDuracao;
    @FXML
    private TableColumn<Musica, String> colEstado;
    @FXML
    private TextArea resumoArea;
    @FXML
    private Button fecharButton;

    public void initialize(URL url, ResourceBundle rb) {
        colTitulo.setCellValueFactory(new PropertyValueFactory<Musica, String>("titulo"));
        colArtista.setCellValueFactory(new PropertyValueFactory<Musica, String>("artista"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<Musica, String>("categoria"));
        colFormato.setCellValueFactory(new PropertyValueFactory<Musica, String>("formato"));
        colDuracao.setCellValueFactory(new PropertyValueFactory<Musica, String>("duracaoFormatada"));
        colEstado.setCellValueFactory(new PropertyValueFactory<Musica, String>("estado"));

        // por omissao: desde 2000 ate hoje (mostra tudo)
        inicioPicker.setValue(LocalDate.of(2000, 1, 1));
        fimPicker.setValue(LocalDate.now());
        atualizar();
    }

    // chamado quando se muda uma das datas
    @FXML
    private void atualizar() {
        LocalDate inicio = inicioPicker.getValue();
        LocalDate fim = fimPicker.getValue();
        if (inicio == null || fim == null) {
            return;
        }

        ArrayList<Musica> lista = new ArrayList<Musica>();
        try {
            lista = MainFX.colecao.listarAdquiridasEntre(inicio, fim);
        } catch (DataInvalidaException e) {
            MainFX.mostrarAlerta(Alert.AlertType.WARNING, "Datas", e.getMessage());
            return;
        }

        // cartoes
        int segundos = 0;
        int emprestadas = 0;
        for (int i = 0; i < lista.size(); i++) {
            segundos = segundos + lista.get(i).getDuracao();
            if (lista.get(i).isEmprestada()) {
                emprestadas++;
            }
        }
        totalLabel.setText("" + lista.size());
        duracaoLabel.setText((segundos / 3600) + "h " + ((segundos % 3600) / 60) + "min");
        emprestadasLabel.setText("" + emprestadas);

        // grafico circular: musicas por categoria
        categoriasChart.getData().clear();
        ArrayList<String> categorias = MainFX.colecao.getCategorias();
        for (int i = 0; i < categorias.size(); i++) {
            int n = 0;
            for (int j = 0; j < lista.size(); j++) {
                if (Auxiliar.iguaisSemMaiusculas(lista.get(j).getCategoria(), categorias.get(i))) {
                    n++;
                }
            }
            if (n > 0) {
                categoriasChart.getData().add(new PieChart.Data(categorias.get(i), n));
            }
        }

        // grafico de barras: musicas por formato
        formatosChart.getData().clear();
        XYChart.Series<String, Number> serie = new XYChart.Series<String, Number>();
        serie.setName("Musicas");
        String[] formatos = { "CD", "Digital" };
        for (int i = 0; i < formatos.length; i++) {
            int n = 0;
            for (int j = 0; j < lista.size(); j++) {
                if (lista.get(j).getFormato().equals(formatos[i])) {
                    n++;
                }
            }
            serie.getData().add(new XYChart.Data<String, Number>(formatos[i], n));
        }
        formatosChart.getData().add(serie);

        // resumo em texto (totais, categorias, emprestimos e amigos)
        resumoArea.setText(MainFX.colecao.estatisticas());

        // tabela
        tabela.setItems(FXCollections.observableArrayList(lista));
        tabela.refresh();
    }

    @FXML
    private void fechar() {
        Stage janela = (Stage) fecharButton.getScene().getWindow();
        janela.close();
    }
}
