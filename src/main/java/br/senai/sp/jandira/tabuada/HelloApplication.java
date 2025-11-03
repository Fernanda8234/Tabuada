package br.senai.sp.jandira.tabuada;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        // definir o tamanho da tela
        stage.setWidth(600);
        stage.setHeight(500);

        // componente principal da tela (um tipo de main)
        VBox root = new VBox();
        Scene scene = new Scene(root);

        // cabeçalho da tela
        VBox header = new VBox();
        header.setStyle("-fx-padding: 10; -fx-background-color: #adf0ff");

        // adicionar o label ao header
        Label labelTitulo = new Label("Tabuada");
        labelTitulo.setStyle("-fx-text-fill: black; -fx-font-size: 25; -fx-font-weight: 600");
        Label labelSubtitulo = new Label("Construa tabuadas sem limites!");
        labelSubtitulo.setStyle("-fx-text-fill: black; -fx-font-size: 15");
        header.getChildren().add(labelTitulo);
        header.getChildren().add(labelSubtitulo);

        // colocar o header no root
        root.getChildren().addAll(header);

        // criar o multiplicando
        HBox multiplicandoBox = new HBox();
        Label labelMultiplicando = new Label("Multiplicando");
        TextField  textFieldMultiplicando = new TextField();

        multiplicandoBox.setStyle("-fx-padding: 10");
        multiplicandoBox.getChildren().add(labelMultiplicando);
        multiplicandoBox.getChildren().add(textFieldMultiplicando);


        // colocar o multiplicandoBox no root
        root.getChildren().add(multiplicandoBox);

        stage.setScene(scene);
        stage.setTitle("Tabuada");
        stage.show();
    }
}
