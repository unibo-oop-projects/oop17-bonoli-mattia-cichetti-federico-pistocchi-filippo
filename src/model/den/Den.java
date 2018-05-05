package model.den;

/**
 * This interface represents the den in frogger and are on top of the world.
 * Dens can be free or not.
 * Frog can go only in free dens.
 */
public interface Den {

    /**
     * 
     * @return true if den is free, else return false
     */
    boolean isDenFree();

    /**
     * Occupy the den.
     */
    void occupy();

    /**
     * 
     * @return the center of the den.
     */
    int getCenter();

}
