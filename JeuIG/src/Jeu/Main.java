package Jeu;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;



public class Main extends Application {
    /**
     * Setting up the graphic Interface
     * @param primaryStage
     */
    @Override
    public void start(Stage primaryStage){
        primaryStage.setTitle("JeuIG");

        BorderPane root = new BorderPane();
        primaryStage.setScene(new Scene(root, 300, 275));
        Button button = new Button("Jouer");
        root.setBottom(button);
        Label buttonlabel = new Label(" ");
        button.setOnAction(new Ecouteur(buttonlabel));


        HBox hbox = new HBox();
        Label hboxlabel1 = new Label("1");
        Label hboxlabel2 = new Label("1");
        Label hboxlabel3 = new Label("1");
        hbox.getChildren().addAll(hboxlabel1, hboxlabel2, hboxlabel3);
        root.setCenter(hbox);
        button.setOnAction(new Ecouteur(hboxlabel1, hboxlabel2, hboxlabel3));


        primaryStage.show();
    }

    /**
     * Principal running program
     * @param args the argument passed
     */
    public static void main(String[] args) {
        launch(args);
    }
}
