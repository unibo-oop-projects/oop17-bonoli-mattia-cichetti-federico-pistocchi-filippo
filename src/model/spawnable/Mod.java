package model.spawnable;

/**
 * 
 * @author Federico Cichetti
 *
 */
public class Mod implements Spawnable {

    private int center;
    private final ModType type;

    /**
     * Creates a Mod.
     * @param center Center of the mod object 
     * @param type Mod type (selected from ModType enumeration)
     */
    public Mod(final int center, final ModType type) {
        this.center = center;
        this.type = type;
    }

    /**
     * 
     */
    @Override
    public void shift(final int speed) {
       //empty
    }

    /**
     * 
     */
    @Override
    public ModType getType() {
        return this.type;
    }

    /**
     * 
     */
    @Override
    public int getCenter() {
        return this.center;
    }

}
