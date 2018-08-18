package controller.movement;

import java.util.Optional;

import javafx.scene.input.KeyCode;
import model.frog.Frog;

public class Pause implements Command{

    @Override
    public void execute(Frog frog, Optional<KeyCode> inputs) {
        System.out.println("Pause command recieved");
        
    }

}
