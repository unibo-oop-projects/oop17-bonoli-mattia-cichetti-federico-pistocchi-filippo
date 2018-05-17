package model.den;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Allows you to create a set of dens.
 */
public final class EndLaneFactory {

    private static final List<Integer> CENTERS = new LinkedList<>(Arrays.asList(300, 600, 900, 1200, 1500));

    private EndLaneFactory() {

    }

    /**
     * @return the list of den.
     */
    public static List<Den> createDenSet() {
        return EndLaneFactory.CENTERS.stream()
                                    .map(p -> new DenImpl(p))
                                    .collect(Collectors.toList());
    }

}
