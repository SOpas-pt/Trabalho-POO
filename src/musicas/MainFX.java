/*
 * Trabalho Pratico de POO 2026/2027 - Tema: As minhas musicas
 * Grupo G06 
 *
 * Elementos do grupo:
 *   - Tomás Leal 53733
 *   - Gonçalo Simoes 52091
 *   - José Baltazar 53590 
 *   - Tomás Santos 54577 
 *
 * Como correr:
 *   - MainFX: versao com interface grafica (JavaFX). Precisa do JavaFX SDK e dos
 *     VM arguments: --module-path "CAMINHO/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml
 *   - MainTexto: versao em texto (menu na consola), nao precisa de JavaFX.
 */

package musicas;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class MainFX extends Application {

    // a colecao e partilhada por todas as janelas
    public static Colecao colecao = new Colecao();

    public void start(Stage janela) throws Exception {
        try {
            colecao = Ficheiros.carregar();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Nao foi possivel ler o ficheiro: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Ficheiro invalido: " + e.getMessage());
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("biblioteca.fxml"));
        Parent root = loader.load();

        janela.setTitle("MyMusic Library");
        janela.setScene(new Scene(root, 1000, 650));
        janela.show();
    }

    // grava a colecao no ficheiro (chamado depois de cada alteracao)
    public static void guardar() {
        try {
            Ficheiros.guardar(colecao);
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Nao foi possivel gravar o ficheiro: " + e.getMessage());
        }
    }

    public static void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
