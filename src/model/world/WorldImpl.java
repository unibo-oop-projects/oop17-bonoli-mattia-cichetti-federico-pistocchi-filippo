package model.world;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import model.den.Den;
import model.den.DenImpl;
import model.lane.Lane;

/**
 *
 */
public class WorldImpl implements World {

    private static final List<Integer> DEN_CENTERS = new LinkedList<>(Arrays.asList(300, 600, 900, 1200, 1500));

    private final List<Lane> lanes;
    private final List<Den> dens;

    /**
     * 
     * @param lanes of the world.
     */
    public WorldImpl(final List<Lane> lanes) {
        this.lanes = lanes;
        this.dens = WorldImpl.DEN_CENTERS.stream()
                                         .map(p -> new DenImpl(p))
                                         .collect(Collectors.toList());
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

}
