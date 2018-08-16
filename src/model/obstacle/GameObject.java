package model.obstacle;

import model.obstacle.GameObjectImpl.GameObjectType;

/**
 * This interface represents an object in a lanes.
 */
public interface GameObject {

    /**
     * 
     * @return the center of the object.
     */
    double getCenter();

    /**
     * 
     * @param newCenter is the new center of the object.
     */
    void setCenter(double newCenter);

    /**
     * 
     * @return the type of the object.
     */
    GameObjectType getGameObjectType();

    /**
     * 
     * @return the width of the object.
     */
    double getWidth();

    /**
     * 
     * @return the base type of the object.
     */
    ObstacleBaseType getBaseType();

    /**
     * An object describing the space occupied by a GameObject.
     * @return the bounding box of the GameObjects.
     */
    GameObjectBoundingBox getBoundingBox();

}
