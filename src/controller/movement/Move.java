package controller.movement;

import java.util.Optional;

import javafx.scene.input.KeyCode;
import model.frog.Frog;
import utilities.Constants;
import utilities.Direction;
/**
 * 
 */
public class Move implements FrogCommand {

    private Direction facing = Direction.FACING_UP;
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
     * Gets the value of field lateralMovementValue.
     * @return lateralMovementValue
     */
    public double getLateralMovementValue() {
        return lateralMovementValue;
    }

    /**
     * Gets the value of field verticalMovementValue.
     * @return verticalMovementValue
     */
    public int getVerticalMovementValue() {
        return verticalMovementValue;
    }

    /**
     * Moves the frog based on the first key in the list. WASD used as directional keys.
     * @param frog the frog game object to move
     * @param inputs the list of key codes received
     */

    public void execute(final Frog frog, final Optional<KeyCode> inputs) {
        if (inputs.isPresent()) {
            switch (inputs.get()) {
            case W:                                                                                              //TODO Changing controls ?
                if (frog.getOccupiedLane() + verticalMovementValue < Constants.WORLD_NUMBER_OF_LANE
                        && frog.getOccupiedLane() + verticalMovementValue >= 0) {
                    facing = Direction.FACING_UP;
                    frog.moveTo(frog.getOccupiedLane() + verticalMovementValue, frog.getCenter());
                }
                break;
            case A:
                if (frog.getCenter() - lateralMovementValue >= Constants.WORLD_LEFT_LIMIT && frog.getCenter() - lateralMovementValue <= Constants.WORLD_RIGHT_LIMIT) {
                    facing = Direction.FACING_LEFT;
                    frog.moveTo(frog.getOccupiedLane(), frog.getCenter() - lateralMovementValue);
                }
                break;
            case S:
                if (frog.getOccupiedLane() - verticalMovementValue >= 0
                        && frog.getOccupiedLane() - verticalMovementValue < Constants.WORLD_NUMBER_OF_LANE) {
                    facing = Direction.FACING_DOWN;
                    frog.moveTo(frog.getOccupiedLane() - verticalMovementValue, frog.getCenter());
                }
                break;
            case D:
                if (frog.getCenter() + lateralMovementValue >= Constants.WORLD_LEFT_LIMIT && frog.getCenter() + lateralMovementValue <= Constants.WORLD_RIGHT_LIMIT) {
                    facing = Direction.FACING_RIGHT;
                    frog.moveTo(frog.getOccupiedLane(), frog.getCenter() + lateralMovementValue);
                }
                break;

            default:
                break;
            }
        }
    }

    /**
     * Getter for the direction the frog is facing towards.
     * @return Direction
     */
    public Direction getFacing() {
        return facing;
    }
}
