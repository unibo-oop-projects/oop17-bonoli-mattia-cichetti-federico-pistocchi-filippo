package model.mod;

/**
 *
 */
public interface Mod {

    /**
     * 
     * @return Mod type as a value of the ModType enumeration
     */
    ModType getType();

    /**
     * 
     * @return center of the Mod
     */
    int getCenter();
}
