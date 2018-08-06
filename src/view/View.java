package view;

public interface View {
    /**
     * start the menu showing the main menu.
     */
    void start();

    /**
     * change the current displayed scene.
     * @param s to be displayed.
     */
    void changeScene(ViewImpl.GameScreen s);

}
