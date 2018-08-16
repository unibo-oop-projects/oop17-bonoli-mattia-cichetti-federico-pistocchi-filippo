package controller.movement;

import java.util.Optional;

import model.frog.Frog;
import model.world.World;
import model.lane.Lane;
import model.lane.LaneType;
import model.mod.ModObstacle;
import model.mod.ModType;
import model.obstacle.GameObject;

/** 
 * Checks if the frog is colliding with any kind of obstacle.
 */
public class FrogCollision {

    /**
     * The frog the checks are made on.
     */
    private final Frog frog;
    /**
     * The lane the frog is currently in.
     */
    private final Lane currentLane;

    /**
     * @param frog the frog the checks are made on.
     * @param world the world the frog is in.
     */
    public FrogCollision(final Frog frog, final World world) {                                                                   //World used in the constructor instead of currentlane due to ease of use
        this.frog = frog;
        this.currentLane = world.getLane().get(frog.getOccupiedLane());
    }

    /**
     * Checks if the frog is hitting a car or is in the river.
     * @return true if the frog is hitting an obstacle or is in the river, false otherwise. 
     */
    public boolean checkCollision() {
        if (currentLane.getLaneType() == LaneType.STREET) {
            for (GameObject gameObject : currentLane.getObstacle()) {
                if (gameObject.getBoundingBox().isColliding(gameObject.getBoundingBox(), frog.getBoundingBox())) {              //If the frog IS colliding on the STREET, meaning that it hit a car 
            return true;                                                                                                        //return TRUE
                }
            }
        } else if (currentLane.getLaneType() == LaneType.RIVER) {
                    for (GameObject gameObject : currentLane.getObstacle()) {
                        if (!gameObject.getBoundingBox().isColliding(gameObject.getBoundingBox(), frog.getBoundingBox())) {     //If the frog IS NOT colliding on the RIVER, meaning that it missed the log
                    return true;                                                                                                //return TRUE
                        }
                    }
                }
        return false;
    }

    /**
     * Checks if the frog has safely reached a den.
     * @return true if the frog is in a den, false otherwise.
     */
    public boolean denReached() {
        if (currentLane.getLaneType() == LaneType.END_LANE) {
            for (GameObject gameObject : currentLane.getObstacle()) {
                if (gameObject.getBoundingBox().isColliding(gameObject.getBoundingBox(), frog.getBoundingBox())) {              //If the frog IS colliding on the END_LANE, meaning it reached a den
                    return true;                                                                                                //return TRUE
                }
            }
        }
        return false;
    }

    /**
     * Checks if the frog has hit a mod.
     * @return true if the frog hit a mod, NULL otherwise.
     */
    public Optional<ModObstacle> modCollision() {
        for (ModObstacle modObject : currentLane.getMods()) {
            if (modObject.getBoundingBox().isColliding(modObject.getBoundingBox(), frog.getBoundingBox())) {
                //If the frog IS colliding a mod on any lane
                currentLane.getMods().remove(modObject);
                return Optional.of(modObject);                                                                                  //return TRUE
            }
        }
        return Optional.empty();
    }
}
