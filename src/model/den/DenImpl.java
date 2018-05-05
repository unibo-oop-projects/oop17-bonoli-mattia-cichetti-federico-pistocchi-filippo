package model.den;

/**
 * 
 */
public class DenImpl implements Den {

    private final int center;
    private boolean siFree;

    /**
     * Constructor.
     * @param center is the center of the den.
     */
    public DenImpl(final int center) {
        this.center = center;
        this.siFree = true;
    }

    /**
     * 
     */
    @Override
    public boolean isDenFree() {
        return this.siFree;
    }

    /**
     * 
     */
    @Override
    public void occupy() {
        this.siFree = false;
    }

    /**
     * 
     */
    @Override
    public int getCenter() {
        return this.center;
    }

}
