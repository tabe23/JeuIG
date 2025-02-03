package Jeu;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.Random;

/**
 * Class For Event Handling
 */
public class Ecouteur implements EventHandler<ActionEvent> {
    private Label coupjoue;
    private int cpt;
    private int cptcoup;
    private Button button1;
    private Button button2;
    private Button button3;
    private  int goal1, goal2, goal3;


    public Ecouteur(){}
    /**
     * Constructor for handling all labels
     */
    public Ecouteur(Label coupjoue, Button button1, Button button2, Button button3) {
        this.coupjoue = coupjoue;
        this.button1 = button1;
        this.button2 = button2;
        this.button3 = button3;
        this.cpt = 0;
        this.cptcoup = 0;
    }

    /**
     * Changing the numbers to pictures
     */
    private void setDiceImage(Button button) {
        String text = button.getText();
        String imagePath = "/ressources/dice" + text + ".png";
        Image image = new Image(getClass().getResourceAsStream(imagePath));
        ImageView icon = new ImageView(image);

        button.setGraphic(icon);
    }


    private void rollDiceForButton(Button button) {
        Random random = new Random();
        String rolledValue = String.valueOf(random.nextInt(6) + 1);
        button.setText(rolledValue);
        setDiceImage(button);
    }

    @Override
    public void handle(ActionEvent event) {
        Object source = event.getSource();
        if (source == button1) {
            rollDiceForButton(button1);
            this.goal1 = Integer.parseInt(button1.getText());
            button1.setText(" ");
            return;
        }
        else{
            if (source == button2) {
                rollDiceForButton(button2);
                this.goal2 = Integer.parseInt(button2.getText());
                button2.setText(" ");
                return;
            }
            else {
                if (source == button3) {
                    rollDiceForButton(button3);
                    this.goal3 = Integer.parseInt(button3.getText());
                    button3.setText(" ");
                    return;
                }
            }
        }

        if(goal1 !=0 && goal2 != 0 && goal3 != 0){
            button1.setMouseTransparent(true);
            button2.setMouseTransparent(true);
            button3.setMouseTransparent(true);


            this.cpt += 1;
            System.out.println("Welcome to JeuIG");
            System.out.printf("The button has been pressed %d times so far \n",cpt);

            Random random = new Random();
            button1.setText(String.valueOf(random.nextInt(6) + 1));
            button2.setText(String.valueOf(random.nextInt(6) + 1));
            button3.setText(String.valueOf(random.nextInt(6) + 1));

            /*
            -Debugging-
            System.out.printf("button1 value %s\n",button1.getText());
            System.out.printf("goal1 value %d\n",goal1);
            System.out.printf("button1 value %s\n",button2.getText());
            System.out.printf("goal1 value %d\n",goal2);
            System.out.printf("button1 value %s\n",button3.getText());
            System.out.printf("goal1 value %d\n",goal3);
             */

            boolean getlab1 = button1.getText().equals(String.valueOf(goal1));
            boolean getlab2 = button2.getText().equals(String.valueOf(goal2));
            boolean getlab3 = button3.getText().equals(String.valueOf(goal3));

            if(getlab1 && getlab2 && getlab3){
                this.cptcoup +=1;
            }

            coupjoue.setText("Hands played: " + cpt + "\nGoal: " + goal1 + goal2 + goal3 + "\nTimes Matched: " + cptcoup);

            setDiceImage(button1);
            button1.setText(" ");
            setDiceImage(button2);
            button2.setText(" ");
            setDiceImage(button3);
            button3.setText(" ");

        }
        else {
            System.out.println("Goal cannot be 000 \n Restart the Application please!!!");
            Platform.exit();
        }
    }
}