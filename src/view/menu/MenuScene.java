package view.menu;

import javafx.scene.Scene;

/**
 * Scene for main menu. it manages all the varius screens of the menu.
 */
public class MenuScene extends Scene {
    /**
     * WIDTH of the menu screen.
     */
    private static final int WIDTH = 600;
    /**
     * HEIGHT of the menu screen.
     */
    private static final int HEIGHT = 600;
    /**
     * sets up the scene.
     */
    private MainMenu mainMenu = new MainMenu();

    /**
     * scene setup.
     */
    public MenuScene() {
        super(new MainMenu(), WIDTH, HEIGHT);
    }
}
