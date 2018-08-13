package controller.input;

import model.frog.Frog;
import java.util.LinkedList;
import javafx.scene.input.KeyCode; //Controller should be distinct from graphic engine

public interface FrogCommand {
    void execute(Frog frog,LinkedList<KeyCode> inputs);
}
