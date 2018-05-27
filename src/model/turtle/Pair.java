package model.turtle;


/**
 * A standard generic Pair<X,Y>, with getters, hashCode, equals, and toString well implemented.
 *
 * @param <X>
 * @param <Y>
 */
public class Pair<X, Y> {

    private final X x;
    private final Y y;

    /**
     * 
     * @param x first.
     * @param y second.
     */
    public Pair(final X x, final Y y) {
        super();
        this.x = x;
        this.y = y;
    }

    /**
     * 
     * @return the X.
     */
    public X getX() {
        return x;
    }

    /**
     * 
     * @return the Y.
     */
    public Y getY() {
        return y;
    }

}
