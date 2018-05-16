package model.lane;

import java.util.List;

import model.spawnable.ObstacleType;

/**
 * With this interface is easier create the world.
 * The world is represented with a list of lane.
 */
public interface WorldBuilder { //potrei includerci le tane

    /**
     * Add a lane without obstacles in the world.
     */
    void addSafeLane();

    /**
     * Add a street in the world, only vehicles can pass through the street.
     * 
     * @param speed is the velocity of obstacles.
     * @param obstacleType is the type of obstacles.
     * @param numObstacle is the number of obstacles.
     */
    void addStreet(int speed, ObstacleType obstacleType, int numObstacle);

    /**
     * Add a river in the world, only logs can pass through the river.
     * 
     * @param speed is the velocity of obstacles.
     * @param obstacleType is the type of obstacles.
     * @param numObstacle is the number of obstacles.
     */
    void addRiver(int speed, ObstacleType obstacleType, int numObstacle);

    /**
     * @return the world.
     */
    List<Lane> build();
}
