/*
 * Trabalho Pratico de POO 2026/2027 - Grupo G99
 * Tema: As minhas musicas
 *
 * Elementos do grupo:
 *   - Nome 1 (n.º ......)
 *   - Nome 2 (n.º ......)
 *   - Nome 3 (n.º ......)
 *   - Nome 4 (n.º ......)
 *
 * Versao com interface grafica (JavaFX). A versao de texto esta em MainTexto.
 */
package musicas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainFX extends Application {

    // A colecao e partilhada por todos os ecras (controllers).
    public static Colecao colecao;

    @Override
    public void start(Stage stage) throws Exception {
        // le o ficheiro antes de abrir a janela
        colecao = Ficheiros.carregar();

        Parent root = FXMLLoader.load(getClass().getResource("Home.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("As minhas musicas");
        stage.setMinWidth(900);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
