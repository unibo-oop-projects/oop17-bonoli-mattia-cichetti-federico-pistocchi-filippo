package view;

import controller.Controller;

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

}
