package controller.input;

import model.frog.Frog;
import java.util.LinkedList;
import javafx.scene.input.KeyCode; //Controller should be distinct from graphic engine

/**
 * Allows the creation of multiples commands which affect the frog.
 */
public interface FrogCommand {
    /**
     * Every command implements his execute method based on the actions it needs to accomplish.
     * @param frog the frog game object to execute the command on
     * @param inputs the list of inputs received 
     */
    void execute(Frog frog, LinkedList<KeyCode> inputs);
}
