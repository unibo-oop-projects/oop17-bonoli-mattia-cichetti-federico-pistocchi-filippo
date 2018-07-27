package view.menu;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import view.MainClass;

/**
 * layout of optionMenu.
 */
public class OptionMenu extends GridPane {

    public OptionMenu() {
        Button back = new Button("Back");
        Label res = new Label("Resolution");
        ChoiceBox<String> resOpt = new ChoiceBox<>();
        resOpt.getItems().addAll("960x640", "1280x800", "1920x1080");
        Label dif = new Label("Difficulty Level");
        ChoiceBox<String> difOpt = new ChoiceBox<>();
        difOpt.getItems().addAll("EASY", "MEDIUM", "HARD");
        Label fps = new Label("FPS");
        ChoiceBox<String> fpsOpt = new ChoiceBox<>();
        fpsOpt.getItems().addAll("60", "30");
        Button save = new Button("Save");

        setAlignment(Pos.CENTER);
        setRowIndex(res, 0);
        setColumnIndex(res, 0);
        setRowIndex(resOpt, 0);
        setColumnIndex(resOpt, 2);
 
        setRowIndex(dif, 1);
        setColumnIndex(dif, 0);
        setRowIndex(difOpt, 1);
        setColumnIndex(difOpt, 2);

        setRowIndex(fps, 2);
        setColumnIndex(fps, 0);
        setRowIndex(fpsOpt, 2);
        setColumnIndex(fpsOpt, 2);

        setRowIndex(back, 4);
        setColumnIndex(back, 0);

        setRowIndex(save, 4);
        setColumnIndex(save, 2);

        getChildren().addAll(res, resOpt, dif, difOpt, fps, fpsOpt, back, save);
        setHgap(50);
        setVgap(20);

        back.setOnAction(e -> MainClass.getMenuScene().setMainMenu());
        save.setOnAction(e -> System.out.println("Settings saved"));
}
}
