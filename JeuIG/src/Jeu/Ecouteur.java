package Jeu;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Label;
import java.util.Random;

/**
 * Class For Event Handling
 */
public class Ecouteur implements EventHandler<ActionEvent> {
    private Label label;
    private int cpt;
    private Label label1;
    private Label label2;
    private Label label3;

    public Ecouteur () {
        this.cpt = 0;
    }

    public Ecouteur (Label label){
        this.label = label;
        this.cpt = 0;
    }
    public Ecouteur(Label label1, Label label2, Label label3) {
        this.label1 = label1;
        this.label2 = label2;
        this.label3 = label3;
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
    }
}