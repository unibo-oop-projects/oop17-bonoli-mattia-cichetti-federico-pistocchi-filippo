package controller.movement;

import java.util.Optional;

import javafx.scene.input.KeyCode;
import model.frog.Frog;

public class Dispatcher {
    private Move move;
    private Pause pause;
    
    public Dispatcher() {
        move = new Move();
        pause = new Pause();        
    }
    
    public void dispatch(Frog frog, Optional<KeyCode> inputs) {
        if (inputs.isPresent()) {
            switch(inputs.get()) {
                case ESCAPE: pause.execute(frog, inputs);
                             break;
                             
                case W: move.execute(frog, inputs);
                        break;
                        
                case A: move.execute(frog, inputs);
                        break;
                
                case S: move.execute(frog, inputs);
                        break;
                
                case D: move.execute(frog, inputs);
                        break;
                        
                default: break;
            }           
        }
    }   

}
