package view.menu;

import javafx.scene.Scene;

/**
 * Scene for main menu. it manages all the various screens of the menu.
 */
public class MenuScene extends Scene {
    private MainMenu mainMenu;
    private OptionMenu optionMenu;
    private LeaderboardMenu leaderMenu;

    /**
     * scene setup.
     * @param width The width of the scene.
     * @param height The height of the scene.
     */
    public MenuScene(final double width, final double height) {
        super(new MainMenu(width, height), width, height);
        this.mainMenu = new MainMenu(width, height);
        this.optionMenu = new OptionMenu();
        this.leaderMenu = new LeaderboardMenu();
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
