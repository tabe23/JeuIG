package Jeu;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Label;

/**
 * Class For Event Handling
 */
public class Ecouteur implements EventHandler<ActionEvent> {
    private Label label;
    private int cpt;

    public Ecouteur () {
        this.cpt = 0;
    }

    public Ecouteur (Label label){
        this.label = label;
        this.cpt = 0;
    }
    @Override
    public void handle(ActionEvent event) {
        this.cpt += 1;
        System.out.println("Welcome to JeuIG");
        System.out.printf("The button has been pressed %d times so far \n",cpt);
    }
}