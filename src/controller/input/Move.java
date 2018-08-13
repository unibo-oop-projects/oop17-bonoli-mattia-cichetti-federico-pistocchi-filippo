package controller.input;

import java.util.LinkedList;

import javafx.scene.input.KeyCode;
import model.frog.Frog;

/**
 * 
 */
public class Move implements FrogCommand {

    /**
     * The amount the frog will move horizontally every input.
     */
    private double lateralMovementValue = 10.0;
    /**
     * The amount the frog will move vertically every input.
     */
    private int verticalMovementValue = 1;

    /**
     * Set the amount the frog will move horizontally every input.
     * @param lateralMovementValue the value the frog will move horizontally every input
     */
    public void setLateralMovementValue(final double lateralMovementValue) {
        this.lateralMovementValue = lateralMovementValue;
    }

    /**
     * Set the amount the frog will move vertically every input, corresponds to the number of lane moved.
     * @param verticalMovementValue the value the frog will move vertically every input
     */
    public void setVerticalMovementValue(final int verticalMovementValue) {
        this.verticalMovementValue = verticalMovementValue;
    }

    /**
     * Moves the frog based on the first key in the list. WASD used as directional keys.
     * @param frog the frog game object to move
     * @param inputs the list of key codes received
     */

    public void execute(final Frog frog, final LinkedList<KeyCode> inputs) {
        if (!inputs.isEmpty()) {
            if (inputs.removeFirst() == KeyCode.W) {
                frog.moveTo(frog.getOccupiedLane() + verticalMovementValue, frog.getCenter());
            } else if (inputs.removeFirst() == KeyCode.A) {
                frog.moveTo(frog.getOccupiedLane(), frog.getCenter() - lateralMovementValue); //Check direction
            } else if (inputs.removeFirst() == KeyCode.S) {
                frog.moveTo(frog.getOccupiedLane() - verticalMovementValue, frog.getCenter());
            } else if (inputs.removeFirst() == KeyCode.D) {
                frog.moveTo(frog.getOccupiedLane(), frog.getCenter() + lateralMovementValue);
            }
        }

    }

}
