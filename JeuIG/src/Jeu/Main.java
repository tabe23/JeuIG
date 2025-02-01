package Jeu;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class Main extends Application {
    /**
     * Setting up the graphical interface
     * @param primaryStage
     */
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("JeuIG");

        BorderPane root = new BorderPane();
        primaryStage.setScene(new Scene(root, 300, 275));

        Button button = new Button("Jouer");
        root.setBottom(button);

        HBox hbox = new HBox(10);
        Label hboxlabel1 = new Label("1");
        Label hboxlabel2 = new Label("1");
        Label hboxlabel3 = new Label("1");
        hbox.getChildren().addAll(hboxlabel1, hboxlabel2, hboxlabel3);
        root.setCenter(hbox);

        BorderPane coup = new BorderPane();
        Label coupjoue = new Label("Hands played: 0\nTimes Matched (421): 0");
        coup.setCenter(coupjoue);
        root.setTop(coup);

        Ecouteur ecouteur = new Ecouteur(coupjoue, hboxlabel1, hboxlabel2, hboxlabel3);
        button.setOnAction(ecouteur);


        Button quitbutton = new Button(" ");
        root.setLeft(quitbutton);
        Image image = new Image(getClass().getResourceAsStream("../ressources/exit.png"),48,48,true,true);
        ImageView icon = new ImageView(image);
        quitbutton.setGraphic(icon);

        quitbutton.setOnAction(event -> Platform.exit());

        primaryStage.show();
    }

    /**
     * Principal running program
     * @param args the arguments passed
     */
    public static void main(String[] args) {
        launch(args);
    }
}
