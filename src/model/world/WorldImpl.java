package model.world;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import model.den.Den;
import model.den.DenImpl;
import model.lane.AbstractLane;
import model.lane.Lane;
import model.lane.LaneType;
import model.lane.LaneWithObstacles;
import model.obstacle.ObstacleBaseType;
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
    private WorldImpl(final List<Lane> lanes, final Set<Obstacle> obstacleReferences) {
        this.lanes = lanes;
        this.dens = WorldImpl.DEN_CENTERS.stream()
                                         .map(p -> new DenImpl(p))
                                         .collect(Collectors.toList());
        this.turtleManager = new TurtleManagerImpl(obstacleReferences);
        new Thread(this.turtleManager).start();
    }

    /**
     * This is a pattern builder for the class world.
     */
    public static class Builder {

        private final Set<Obstacle> turtleReference = new HashSet<>();
        private final List<Lane> lanes = new LinkedList<>();
        private boolean addTurtle;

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
                public Optional<ObstacleType> getObstacleType() {
                    return Optional.empty();
                }

                @Override
                public Set<Double> getObstacle() {
                    return new HashSet<>();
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
            this.lanes.add(new LaneWithObstacles(obstacleType, this.createObstacleSet(obstacleType, numObstacle), speed, LaneType.STREET));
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
<<<<<<< HEAD
            if (obstacleType.getBaseType() == ObstacleBaseType.VEHICLE || numObstacle > obstacleType.getMaxPerLane()) {
=======
            if (obstacleType.getBaseType() != ObstacleBaseType.LOG || numObstacle > obstacleType.getMaxPerLane()) {
>>>>>>> NEWB
                throw new IllegalArgumentException();
            }
            this.lanes.add(new LaneWithObstacles(obstacleType, this.createObstacleSet(obstacleType, numObstacle), speed, LaneType.RIVER));
            return this;
        }

        /**
         * @return the class World builded.
         */
        public World build() {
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
<<<<<<< HEAD
        private Set<Obstacle> createObstacleSet(final ObstacleType obstacleType, final int numObstacle) {
            this.addTurtle = false;
            return IntStream.range(0, numObstacle)
                            .mapToObj(a -> new ObstacleImpl(obstacleType.getWidth() / 2 + a * obstacleType.getWidth() + a * obstacleType.getDistance() + 1, obstacleType))
                            .peek(t -> {
                                if (!this.addTurtle) {
                                    this.turtleReference.add(t);
                                    this.addTurtle = true;
                                }
                            })
                            .collect(Collectors.toSet());
=======
        private Set<Double> createObstacleSet(final ObstacleType obstacleType, final int numObstacle) {
            final Set<Double> set = new HashSet<>();
            for (int i = 0; i < numObstacle; i++) {
                set.add(obstacleType.getWidth() / 2 + i * obstacleType.getWidth() + i * obstacleType.getDistance() + 1);
            }
            return set;
>>>>>>> NEWB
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
