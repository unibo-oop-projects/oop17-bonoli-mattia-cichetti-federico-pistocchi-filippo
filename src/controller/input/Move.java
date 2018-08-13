package controller.input;

import java.util.LinkedList;

import javafx.scene.input.KeyCode;
import model.frog.Frog;


public class Move implements FrogCommand {
    
    private final static double LATERAL_MOVEMENT_VALUE = 10.0;

    public void execute(Frog frog, LinkedList<KeyCode> inputs) {
        if(!inputs.isEmpty()) {
            if(inputs.removeFirst() == KeyCode.W) {
                frog.moveTo(frog.getOccupiedLane()+1, frog.getCenter());
            }else if(inputs.removeFirst() == KeyCode.A) {
                frog.moveTo(frog.getOccupiedLane(), frog.getCenter()-LATERAL_MOVEMENT_VALUE);//Check direction
            }else if(inputs.removeFirst() == KeyCode.S) {
                frog.moveTo(frog.getOccupiedLane()-1, frog.getCenter());
            }else if(inputs.removeFirst() == KeyCode.D) {
                frog.moveTo(frog.getOccupiedLane(), frog.getCenter()+LATERAL_MOVEMENT_VALUE);
            }
        }

    }

}
