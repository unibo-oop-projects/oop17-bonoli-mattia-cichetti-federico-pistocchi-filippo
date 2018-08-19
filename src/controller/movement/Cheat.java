package controller.movement;

import java.util.Optional;

import javafx.scene.input.KeyCode;
import model.GameLogicImpl;
import model.frog.Frog;

public class Cheat implements Command{

    /**
     * Allows the user to toggle a mode which ignores obstacles collisions, basically cheating
     * @param frog the frog to set 
     */
    public void execute(final Frog frog, final Optional<KeyCode> inputs) {
        System.out.println("Cheat command recieved!");
        frog.toggleCheating();
    }

}
