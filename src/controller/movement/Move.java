package controller.movement;

import java.util.Optional;

import javafx.scene.input.KeyCode;
import model.frog.Frog;
import utilities.Constants;
import utilities.Direction;
/**
 * 
 */
public class Move implements Command {

    /**
     * Moves the frog based on the first key in the list. WASD used as directional keys.
     * @param frog the frog game object to move
     * @param inputs the list of key codes received
     */

    public void execute(final Frog frog, final Optional<KeyCode> inputs) {
        if (inputs.isPresent()) {
            switch (inputs.get()) {
            case W:                                                                                              //TODO Changing controls ?
                if (frog.getOccupiedLane() + frog.getVerticalMovementValue() < Constants.WORLD_NUMBER_OF_LANE
                        && frog.getOccupiedLane() + frog.getVerticalMovementValue() >= 0) {
                    frog.setFacing(Direction.FACING_UP);
                    frog.moveTo(frog.getOccupiedLane() + frog.getVerticalMovementValue(), frog.getCenter());
                }
                break;
            case A:
                if (frog.getCenter() - frog.getLateralMovementValue() >= Constants.WORLD_LEFT_LIMIT && frog.getCenter() - frog.getLateralMovementValue() <= Constants.WORLD_RIGHT_LIMIT) {
                    frog.setFacing(Direction.FACING_LEFT);
                    frog.moveTo(frog.getOccupiedLane(), frog.getCenter() - frog.getLateralMovementValue());
                }
                break;
            case S:
                if (frog.getOccupiedLane() - frog.getVerticalMovementValue() >= 0
                        && frog.getOccupiedLane() - frog.getVerticalMovementValue() < Constants.WORLD_NUMBER_OF_LANE) {
                    frog.setFacing(Direction.FACING_DOWN);
                    frog.moveTo(frog.getOccupiedLane() - frog.getVerticalMovementValue(), frog.getCenter());
                }
                break;
            case D:
                if (frog.getCenter() + frog.getLateralMovementValue() >= Constants.WORLD_LEFT_LIMIT && frog.getCenter() + frog.getLateralMovementValue() <= Constants.WORLD_RIGHT_LIMIT) {
                    frog.setFacing(Direction.FACING_RIGHT);
                    frog.moveTo(frog.getOccupiedLane(), frog.getCenter() + frog.getLateralMovementValue());
                }
                break;

            default:
                break;
            }
        }
    }


}
