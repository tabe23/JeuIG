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
        for(int i = 0; i <3; i ++){
            Label hboxlabel = new Label("1");
            hbox.getChildren().add(hboxlabel);
        }
        root.setCenter(hbox);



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
