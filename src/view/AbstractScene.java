package view;

import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.Parent;
import javafx.scene.Scene;
/**
 * template class for application Scene.
 */
public abstract class AbstractScene extends Scene {
    /**
     * font size property.
     */
    protected DoubleProperty fontSize = new SimpleDoubleProperty(this.widthProperty().divide(25.0).get());

    public AbstractScene(Parent root, double width, double height) {
        super(root, width, height);
        this.getStylesheets().add((getClass().getResource("/style.css").toExternalForm()));
        root.styleProperty().bind(Bindings.format("-fx-font-size: %.2fpt;", fontSize));
    }

    /**
     * initialize scene data.
     */
    public abstract void initialize();

}
