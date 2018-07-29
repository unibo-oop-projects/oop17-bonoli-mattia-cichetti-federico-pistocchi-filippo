package tests;

import org.junit.Test;

import model.obstacle.ObstacleType;
import model.world.World;
import model.world.WorldImpl;

/**
 * Unit tests for Turtles.
 */
public class TestTurtle {

    /**
     * WorldImpl tests.
     */
    @Test
    public void testWorldCreation() {

        final World world = new WorldImpl.Builder().addSafeLane()
                .addStreet(2, ObstacleType.PURPLE_CAR, 4)
                .addStreet(4, ObstacleType.RACE_CAR, 2)
                .addStreet(2, ObstacleType.WHITE_CAR, 3)
                .addStreet(2, ObstacleType.TRUCK, 3)
                .addStreet(2, ObstacleType.TRUCK, 3)
                .addSafeLane()
                .addRiverWithTurtle(2, 3, 3)
                .addRiver(2, ObstacleType.MEDIUM_LOG, 2)
                .addRiver(4, ObstacleType.SMALL_LOG, 4)
                .addRiverWithTurtle(3, 3, 2)
                .addRiver(4, ObstacleType.SMALL_LOG, 4)
                .build();

        world.getLane().get(10).getObstacle().forEach(o -> System.out.println(o.getCenter()));

        world.getLane().get(10).getObstacle().forEach(o -> System.out.println(world.geTurtleManager().isTurtleFlagged(o)));

    }
}
