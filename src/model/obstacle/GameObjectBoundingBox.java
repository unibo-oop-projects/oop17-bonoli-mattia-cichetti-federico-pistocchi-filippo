package model.obstacle;

/**
 * Describes the space occupied by a GameObject, allowing for collision management.
 */
public class GameObjectBoundingBox {

    /**
     * Both edges of the space occupied by a GameObject.
     */
    private final double leftEdge, rightEdge;

    /**
     * An object describing the space occupied by a GameObject.
     * @param gameObject the GameObject of which the occupied space is needed 
     */
    public GameObjectBoundingBox(final GameObject gameObject) {
        this.leftEdge = gameObject.getCenter() - gameObject.getWidth() / 2;
        this.rightEdge = gameObject.getCenter() + gameObject.getWidth() / 2;
    }

    /**
     * Checks the collision between two bounding boxes.
     * @param box1 The first bounding box to check for collision
     * @param box2 The second bounding box to check for collision
     * @return true if the boxes are colliding, false otherwise
     */
    public boolean isColliding(final GameObjectBoundingBox box1, final GameObjectBoundingBox box2) {
        return (box1.rightEdge < box2.leftEdge || box1.leftEdge > box2.rightEdge);
    }
}
