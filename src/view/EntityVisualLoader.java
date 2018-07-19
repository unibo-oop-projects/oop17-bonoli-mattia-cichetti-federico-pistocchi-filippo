package view;

import java.util.HashMap;
import java.util.Map;

import javafx.scene.image.Image;

/**
 * A class that basically translates the type of entity to draw to its path as a file.
 * It contains a map <String, Image> that keeps already loaded images for faster access (like a cache).
 * EntityVisualLoader uses the Singleton pattern for initialization.
 */
public final class EntityVisualLoader {

    private static EntityVisualLoader visualLoader;
    private final Map<String, Image> cache;

    private EntityVisualLoader() {
        cache = new HashMap<>();
    }

    /**
     * Method to get the only instance of the EntityVisualLoader Singleton.
     * @return SINGLETON 
     */
    public static EntityVisualLoader getVisualLoader() {
        if (visualLoader == null) {
            visualLoader = new EntityVisualLoader();
        }
        return visualLoader;
    }
    //TODO
}
