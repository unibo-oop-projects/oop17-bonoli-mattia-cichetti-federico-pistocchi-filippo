package model.den;

/**
 *
 */
public class DenImpl implements Den {

    private final double center;
    private boolean isFree;

    /**
     * Constructor.
     * @param center is the center of the den.
     */
    public DenImpl(final double center) {
        this.center = center;
        this.isFree = true;
    }

    /**
     *
     */
    @Override
    public boolean isDenFree() {
        return this.isFree;
    }

    /**
     *
     */
    @Override
    public void occupy() {
        this.isFree = false;
    }

    /**
     *
     */
    @Override
    public double getCenter() {
        return this.center;
    }

    /**/
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(center);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    /**/
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        DenImpl other = (DenImpl) obj;
        if (Double.doubleToLongBits(center) != Double.doubleToLongBits(other.center)) {
            return false;
        }
        return true;
    }
}
