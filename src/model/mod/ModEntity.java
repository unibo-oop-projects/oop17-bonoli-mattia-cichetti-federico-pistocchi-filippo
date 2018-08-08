package model.mod;

import model.obstacle.ObstacleBaseType;

/**
 *
 */
public class ModEntity implements ModObstacle {

    private double center;
    private final ModType modType;

    /**
     * Constructor for the ModEntity.
     * @param center the center of the mod
     * @param type the type of this mod
     */
    public ModEntity(final double center, final ModType type) {
        this.center = center;
        this.modType = type;
    }

    /**/
    @Override
    public double getCenter() {
        return this.center;
    }

    /** A ModEntity does not move. */
    @Override
    public void setCenter(final double newCenter) {
    }

    /**/
    @Override
    public double getWidth() {
        return this.modType.getLength();
    }

    /**/
    @Override
    public ObstacleBaseType getBaseType() {
        return ObstacleBaseType.MOD;
    }

    /**/
    @Override
    public String getTextureLocation() {
        return this.modType.getTextureLocation();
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
        ModEntity other = (ModEntity) obj;
        if (Double.doubleToLongBits(center) != Double.doubleToLongBits(other.center)) {
            return false;
        }
        return true;
    }

    /**/
    @Override
    public ModType getModType() {
        return this.modType;
    }

}
