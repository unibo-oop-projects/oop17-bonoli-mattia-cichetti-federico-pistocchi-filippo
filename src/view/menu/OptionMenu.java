package view.menu;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import view.View;
import view.ViewImpl;

/**
 * layout of optionMenu.
 */
public class OptionMenu extends Scene {
    /**
     * @param width of the scene
     * @param height of the scene
     * @param v view reference
     */
    public OptionMenu(final double width, final double height, final View v) {
        super(new GridPane(), width, height);
        final GridPane pane = (GridPane) getRoot();
        final View view = v;
        final Button back = new Button("Back");
        final Label res = new Label("Resolution");
        final ChoiceBox<String> resOpt = new ChoiceBox<>();
        resOpt.getItems().addAll("960x640", "1280x800", "1920x1080");
        final Label dif = new Label("Difficulty Level");
        final ChoiceBox<String> difOpt = new ChoiceBox<>();
        difOpt.getItems().addAll("EASY", "MEDIUM", "HARD");
        final Label fps = new Label("FPS");
        final ChoiceBox<String> fpsOpt = new ChoiceBox<>();
        fpsOpt.getItems().addAll("60", "30");
        final Button save = new Button("Save");

        pane.setAlignment(Pos.CENTER);
        GridPane.setRowIndex(res, 0);
        GridPane.setColumnIndex(res, 0);
        GridPane.setRowIndex(resOpt, 0);
        GridPane.setColumnIndex(resOpt, 2);
 
        GridPane.setRowIndex(dif, 1);
        GridPane.setColumnIndex(dif, 0);
        GridPane.setRowIndex(difOpt, 1);
        GridPane.setColumnIndex(difOpt, 2);

        GridPane.setRowIndex(fps, 2);
        GridPane.setColumnIndex(fps, 0);
        GridPane.setRowIndex(fpsOpt, 2);
        GridPane.setColumnIndex(fpsOpt, 2);

        GridPane.setRowIndex(back, 4);
        GridPane.setColumnIndex(back, 0);

        GridPane.setRowIndex(save, 4);
        GridPane.setColumnIndex(save, 2);

        pane.getChildren().addAll(res, resOpt, dif, difOpt, fps, fpsOpt, back, save);
        pane.setHgap(50);
        pane.setVgap(20);

        back.setOnAction(e -> view.changeScene(ViewImpl.GameScreen.MAINMENU));
        save.setOnAction(e -> System.out.println("Settings saved"));
}
}
