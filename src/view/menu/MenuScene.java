package view.menu;

import javafx.scene.Scene;
import view.GameView;

/**
 * Scene for main menu. it manages all the various screens of the menu.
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

    private MainMenu mainMenu;
    private OptionMenu optionMenu;
    private LeaderboardMenu leaderMenu;
    /**
     * scene setup.
     */
    public MenuScene() {
        super(new MainMenu(), WIDTH, HEIGHT);
        mainMenu = (MainMenu) this.getRoot();
        optionMenu = new OptionMenu();
        leaderMenu = new LeaderboardMenu();
    }

    /**
     * set mainMenu as root of the scene.
     */
    public void setMainMenu() {
        setRoot(mainMenu);
    }
    /**
     * set optionMenu as root of the scene.
     */
    public void setOptionMenu() {
        setRoot(optionMenu);
    }
    /**
     * set leaderMenu as root of the scene.
     */
    public void setLeaderMenu() {
        setRoot(leaderMenu);
    }
}
