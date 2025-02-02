package Jeu;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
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
        primaryStage.setScene(new Scene(root, 500, 275));

        Button button = new Button("Jouer");
        root.setBottom(button);

        HBox hbox = new HBox();
        Button hboxbutton1 = new Button("Click to set goal");
        hboxbutton1.setId("1");
        Button hboxbutton2 = new Button("Click to set goal");
        hboxbutton2.setId("2");
        Button hboxbutton3 = new Button("Click to set goal");
        hboxbutton3.setId("3");
        hbox.getChildren().addAll(hboxbutton1, hboxbutton2, hboxbutton3);
        root.setCenter(hbox);

        BorderPane coup = new BorderPane();
        Label coupjoue = new Label("Hands played: 0\nGoal: Not set");
        coupjoue.setStyle("-fx-text-fill: white;");
        coup.setCenter(coupjoue);
        root.setTop(coup);

        Ecouteur ecouteur = new Ecouteur(coupjoue, hboxbutton1, hboxbutton2, hboxbutton3);
        button.setOnAction(ecouteur);
        hboxbutton1.setOnAction(ecouteur);
        hboxbutton2.setOnAction(ecouteur);
        hboxbutton3.setOnAction(ecouteur);


        Button quitbutton = new Button(" ");
        root.setLeft(quitbutton);
        Image image = new Image(getClass().getResourceAsStream("../ressources/exit.png"),48,48,true,true);
        ImageView icon = new ImageView(image);
        quitbutton.setGraphic(icon);

        quitbutton.setOnAction(event -> Platform.exit());

        Image backgroundImage = new Image(getClass().getResource("../ressources/bgrnd.jpg").toExternalForm());

        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(100, 100, true, true, false, true)
        );
        root.setBackground(new Background(background));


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
