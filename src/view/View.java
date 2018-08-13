package view;

import java.util.List;

import controller.Controller;
import utilities.Pair;
import view.game.ViewableEntity;

/**
 * View interface.
 */
public interface View {
    /**
     * start the menu showing the main menu.
     */
    void startMenu();

    /**
     * change the current displayed scene.
     * @param s to be displayed.
     * @return current displayed scene after change
     */
    AbstractScene changeScene(ViewImpl.GameScreen s);
    /**
     * set controller reference in view.
     * @param c controller
     */
    void setController(Controller c);
    /**
     * getter for controller.
     * @return controller
     */
    Controller getController();

    /**
     * draw method to render objects.
     * @param l list of updated entities
     */
    void draw(List<ViewableEntity> l);

    /**
     * draw method to render dens.
     * @param dens list of den positions and whether they are free or not (isFree)
     */
    void drawDens(List<Pair<Double, Boolean>> dens);

    /**
     * @param newRemainingTime percent of time left.
     */
    void updateTimer(double newRemainingTime);
}
