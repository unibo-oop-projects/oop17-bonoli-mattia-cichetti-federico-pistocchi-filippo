package view;

/**
 * This class makes it easier and more readable to send information from the controller 
 * to the main Game View.
 */
public class EntityViewInfo {

    private final double center;
    private final double width;
    private final String texture;
    private final int laneNum;

    /**
     * Simple constructor for an EntityView element.
     * @param center the position of the entity center in its lane.
     * @param width how "long" is the entity.
     * @param texture the texture of this entity.
     * @param laneNum the number of the lane this entity is currently on.
     */
    public EntityViewInfo(final double center, final double width, 
                            final String texture, final int laneNum) {
        this.center = center;
        this.width = width;
        this.texture = texture;
        this.laneNum = laneNum;
    }

    /**
     * Getter for the center of the entity.
     * @return center
     */
    public double getCenter() {
        return center;
    }

    /**
     * getter for the width of this entity.
     * @return width
     */
    public double getWidth() {
        return width;
    }

    /**
     * getter for the texture of this entity.
     * @return texture
     */
    public String getTexture() {
        return texture;
    }

    /**
     * Getter for the lane number of this entity.
     * @return laneNum
     */
    public int getLaneNum() {
        return laneNum;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(center);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + laneNum;
        result = prime * result + ((texture == null) ? 0 : texture.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        EntityViewInfo other = (EntityViewInfo) obj;
        if (Double.doubleToLongBits(center) != Double.doubleToLongBits(other.center))
            return false;
        if (laneNum != other.laneNum)
            return false;
        if (texture == null) {
            if (other.texture != null)
                return false;
        } else if (!texture.equals(other.texture))
            return false;
        return true;
    }
}
