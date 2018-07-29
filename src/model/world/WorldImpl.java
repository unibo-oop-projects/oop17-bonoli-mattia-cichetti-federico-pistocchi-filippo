package model.world;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import model.den.Den;
import model.den.DenImpl;
import model.lane.AbstractLane;
import model.lane.Lane;
import model.lane.LaneType;
import model.lane.LaneWithObstacles;
import model.obstacle.Obstacle;
import model.obstacle.ObstacleBaseType;
import model.obstacle.ObstacleImpl;
import model.obstacle.ObstacleType;
import model.turtle.TurtleManager;
import model.turtle.TurtleManagerImpl;

/**
 *
 */
public final class WorldImpl implements World { //NOPMD

    /* Suppressed warning "Class cannot be instantiated and does not provide any static methods or fields"
     * This is not correct because there's a public constructor so class can be instantiated.
     */

    private static final List<Integer> DEN_CENTERS = new LinkedList<>(Arrays.asList(300, 600, 900, 1200, 1500));
    private static final int NUMBER_OF_LANE = 12;

    private final List<Lane> lanes;
    private final List<Den> dens;
    private final TurtleManager turtleManager;

    /**
     * 
     * @param lanes of the world.
     * @param obstacleReferences are the turtles that can go down.
     */
    private WorldImpl(final List<Lane> lanes, final Set<Obstacle> turtleFlagged) {
        this.lanes = lanes;
        this.dens = WorldImpl.DEN_CENTERS.stream()
                                         .map(p -> new DenImpl(p))
                                         .collect(Collectors.toList());
        this.turtleManager = new TurtleManagerImpl(turtleFlagged);
        new Thread(this.turtleManager).start();
    }

    /**
     * This is a pattern builder for the class world.
     */
    public static class Builder {

        private final Set<Obstacle> turtleReference = new HashSet<>();
        private final List<Lane> lanes = new LinkedList<>();

        /**
         * Add a lane without obstacles in the world.
         * @return the builder.
         */
        public Builder addSafeLane() {
            this.lanes.add(new AbstractLane(LaneType.SAFE) {

                @Override
                public void setSpeed(final int speed) {

                }

                @Override
                public double getSpeed() {
                    return 0;
                }

                @Override
                public void update() {

                }

                @Override
                public List<Obstacle> getObstacle() {
                    return new LinkedList<>();
                }
            });

            return this;

        }

        /**
         * Add a street in the world, only vehicles can pass through the street.
         * 
         * @param speed is the velocity of obstacles.
         * @param obstacleType is the type of obstacles.
         * @param numObstacle is the number of obstacles.
         * @return the builder.
         */
        public Builder addStreet(final int speed, final ObstacleType obstacleType, final int numObstacle) {
            if (obstacleType.getBaseType() != ObstacleBaseType.VEHICLE || numObstacle > obstacleType.getMaxPerLane()) {
                throw new IllegalArgumentException();
            }
            this.lanes.add(new LaneWithObstacles(this.createObstacleSet(obstacleType, numObstacle), speed, LaneType.STREET));
            return this;
        }

        /**
         * Add a river with logs in the world.
         * 
         * @param speed is the velocity of obstacles.
         * @param obstacleType is the type of obstacles.
         * @param numObstacle is the number of obstacles.
         * @return the builder.
         */
        public Builder addRiver(final int speed, final ObstacleType obstacleType, final int numObstacle) {
            if (obstacleType.getBaseType() != ObstacleBaseType.LOG || numObstacle > obstacleType.getMaxPerLane()) {
                throw new IllegalArgumentException();
            }
            this.lanes.add(new LaneWithObstacles(this.createObstacleSet(obstacleType, numObstacle), speed, LaneType.RIVER));
            return this;
        }

        /**
         * Add a river with turtles.
         * @param speed is the velocity of turtles.
         * @param numOfGroup is the number of groups of turtles.
         * @param grouppedBy is the number of turtles in a group.
         * @return the builder.
         */
        public Builder addRiverWithTurtle(final int speed, final int numOfGroup, final int grouppedBy) {
            // missing some checks
            this.lanes.add(new LaneWithObstacles(this.createTurtleSet(numOfGroup, grouppedBy), speed, LaneType.RIVER));
            return this;
        }

        /**
         * @return the class World builded.
         */
        public World build() { // gestione che le lane siano 5 street e poi 5 river
            if (this.lanes.size() != WorldImpl.NUMBER_OF_LANE) {
                throw new UnsupportedOperationException();
            } else {
                return new WorldImpl(this.lanes, this.turtleReference);
            }
        }

        /**
         * Creates an obstacle set with the following parameters.
         * @param obstacleType
         * @param numObstacle
         * @return the obstacle set.
         */
        private List<Obstacle> createObstacleSet(final ObstacleType obstacleType, final int numObstacle) {
            return IntStream.range(0, numObstacle)
                            .mapToObj(a -> new ObstacleImpl(obstacleType.getWidth() / 2 + a * obstacleType.getWidth() + a * obstacleType.getDistance() + 1, obstacleType))
                            .collect(Collectors.toList());
        }

        private List<Obstacle> createTurtleSet(final int numberOfGroup, final int grouppedBy) { // gestione input grandi e impossibili
            final List<Obstacle> turtleSet = new LinkedList<>();
            // flaggare le tarte
            int loop = 0;
            int counter = 1;
            boolean flagged = false;
            double distance = 0;
            for (int i = 0; i < numberOfGroup; i++) {
                for (int j = 0; j < grouppedBy; j++) {
                    final Obstacle obstacle = new ObstacleImpl(ObstacleType.TURTLE.getWidth() / 2 * (counter + loop) + distance, ObstacleType.TURTLE);
                    turtleSet.add(obstacle);
                    counter++;
                    loop++;
                    if (!flagged) {
                        this.turtleReference.add(obstacle);
                    }
                }
                flagged = true;
                distance += ObstacleType.TURTLE.getDistance() * grouppedBy;
            }
            return turtleSet;
        }

    }

    /**
     * 
     */
    @Override
    public List<Lane> getLane() {
        return this.lanes;
    }

    /**
     * 
     */
    @Override
    public List<Den> getDen() {
        return this.dens;
    }

    @Override
    public TurtleManager geTurtleManager() {
        return this.turtleManager;
    }

}
