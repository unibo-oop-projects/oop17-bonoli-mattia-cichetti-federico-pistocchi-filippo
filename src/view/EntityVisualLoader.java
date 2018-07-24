package view;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

import javafx.scene.image.Image;

/**
 * A class that basically translates the type of entity to draw to the corresponding Image.
 * It contains a map <TranslationToFile, Image> that keeps already loaded images for faster access (like a cache).
 * EntityVisualLoader uses the Singleton pattern for initialisation.
 */
public final class EntityVisualLoader {

    private static EntityVisualLoader visualLoader;
    private final Map<TranslationToFile, Image> cache;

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

    /**
     * Method that simply gets the needed resources from files following the TranslationToFile
     * enumeration and saves the resulting images to a cache. Obviously, if there are any problems
     * locating the files, it throws a FileNotFoundException.
     * @param t the name of the entity to get
     * @return the selected Image
     * @throws FileNotFoundException 
     */
    public Image getResource(final TranslationToFile t) throws FileNotFoundException {
        //If Image was cached already, the method takes it from the internal map, so it's faster
        //and doesn't need access to the filesystem.
        if (cache.containsKey(t)) {
            return cache.get(t);
        }
        //else: Image is loaded from file.
        BufferedInputStream str = new BufferedInputStream(new FileInputStream(t.getUrl()));
        final Image img = new Image(str);
        cache.put(t, img);
        return img;
    }
}
