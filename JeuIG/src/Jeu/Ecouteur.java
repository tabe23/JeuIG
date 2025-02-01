package Jeu;

import com.sun.javafx.menu.MenuItemBase;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Random;

/**
 * Class For Event Handling
 */
public class Ecouteur implements EventHandler<ActionEvent> {
    private Label coupjoue;
    private int cpt;
    private int cptcoup;
    private Label label1;
    private Label label2;
    private Label label3;

    /**
     * Constructor for handling all labels
     */
    public Ecouteur(Label coupjoue, Label label1, Label label2, Label label3) {
        this.coupjoue = coupjoue;
        this.label1 = label1;
        this.label2 = label2;
        this.label3 = label3;
        this.cpt = 0;
        this.cptcoup = 0;
    }

    /**
     * Changing the numbers to pictures
     */
    private void setDiceImage(Label label) {
        String text = label.getText();
        label.setText(" ");

        String imagePath = "/ressources/dice" + text + ".png";
        Image image = new Image(getClass().getResourceAsStream(imagePath));
        ImageView icon = new ImageView(image);

        label.setGraphic(icon);
    }

    /**
     * Fonction to handle the events
     * @param event
     */
    @Override
    public void handle(ActionEvent event) {
        this.cpt += 1;
        System.out.println("Welcome to JeuIG");
        System.out.printf("The button has been pressed %d times so far \n",cpt);


        Random random = new Random();
        label1.setText(String.valueOf(random.nextInt(6) + 1));
        label2.setText(String.valueOf(random.nextInt(6) + 1));
        label3.setText(String.valueOf(random.nextInt(6) + 1));

        boolean getlab1 = label1.getText().equals("4");
        boolean getlab2 = label2.getText().equals("2");
        boolean getlab3 = label3.getText().equals("1");

        if(getlab1 && getlab2 && getlab3){
            this.cptcoup +=1;
        }

        coupjoue.setText("Hands played: " + cpt + "\nTimes Matched(421): " + cptcoup);

        setDiceImage(label1);
        setDiceImage(label2);
        setDiceImage(label3);

    }
}