package model.mod;

/**
 *
 */
public class ModImpl implements Mod {

    private final int center;
    private final ModType type;

    /**
     * Creates a Mod.
     * @param center Center of the mod object 
     * @param type Mod type (selected from ModType enumeration)
     */
    public ModImpl(final int center, final ModType type) {
        this.center = center;
        this.type = type;
    }

    /**
     * 
     * @return Mod type
     */
    public ModType getType() {
        return this.type;
    }

    /**
     * 
     * @return center of the Mod
     */
    public int getCenter() {
        return this.center;
    }

}
