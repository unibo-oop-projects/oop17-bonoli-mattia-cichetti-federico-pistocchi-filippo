package controller.movement;

import java.util.Optional;

import javafx.scene.input.KeyCode;
import model.frog.Frog;

/**
 * Allows the user to toggle a mode which ignores obstacles collisions, basically cheating.
 */
public class Cheat implements Command {

    /**
     * Toggles a mode which ignores obstacles collisions.
     * @param frog the frog to set
     * @param inputs the inputs received 
     */
    public void execute(final Frog frog, final Optional<KeyCode> inputs) {
        System.out.println("Cheat command recieved!");
        frog.toggleCheating();
    }

}
