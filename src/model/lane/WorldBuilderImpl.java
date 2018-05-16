package model.lane;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import model.spawnable.Spawnable;
import model.spawnable.ObstacleImpl;
import model.spawnable.ObstacleType;

/**
 * 
 * @author filippo
 *
 */
public class WorldBuilderImpl implements WorldBuilder {

    private final List<Lane> world;

    /**
     * 
     */
    public WorldBuilderImpl() {
        this.world = new LinkedList<>();
    }

    /**
     * 
     */
    @Override
    public void addSafeLane() {
        this.world.add(new AbstractLaneWithMod() {

            @Override
            public void update() {

            }

            @Override
            public LaneType getType() {
                return LaneType.SAFE;
            }

            @Override
            public Optional<Set<Spawnable>> getObstacle() {
                return Optional.empty();
            }
        });
    }

    /**
     * 
     */
    @Override
    public void addStreet(final int speed, final ObstacleType obstacleType, final int numObstacle) {
        this.world.add(new LaneWithObstacles(this.createObstacleSet(obstacleType, numObstacle), speed, LaneType.STREET));
    }

    /**
     * 
     */
    @Override
    public void addRiver(final int speed, final ObstacleType obstacleType, final int numObstacle) {
        this.world.add(new LaneWithObstacles(this.createObstacleSet(obstacleType, numObstacle), speed, LaneType.RIVER));
    }

    /**
     * 
     */
    @Override
    public List<Lane> build() {
        return this.world;
    }

    /**
     * 
     * @param obstacleType
     * @param numObstacle
     * @return
     */
    private Set<Spawnable> createObstacleSet(final ObstacleType obstacleType, final int numObstacle) { // 1 magic number
        return IntStream.range(0, numObstacle)
                        .mapToObj(a -> new ObstacleImpl(obstacleType.getWidth() / 2 + a * obstacleType.getWidth() + a * obstacleType.getDistance() + 1, obstacleType))
                        .collect(Collectors.toSet());
    }

}
