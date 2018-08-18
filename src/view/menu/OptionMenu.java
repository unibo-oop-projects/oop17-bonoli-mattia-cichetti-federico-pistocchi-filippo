package view.menu;

import controller.GameDifficult;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import utilities.Constants;
import view.AbstractScene;
import view.View;
import view.ViewImpl;

/**
 * layout of optionMenu.
 */
public class OptionMenu extends AbstractScene {

    private boolean resizable = ViewImpl.RES_DEFAULT;
    /**
     * @param width of the scene
     * @param height of the scene
     * @param v view reference
     */
    public OptionMenu(final double width, final double height, final View v) {
        super(new BorderPane(), width, height);
        final BorderPane mainPane = (BorderPane) getRoot();
        final View view = v;
        final GridPane pane = new GridPane();
        final Label title = new Label("OPTIONS");
        final Button back = new Button("MENU");
        final Label resLabel = new Label("Resizable Window (glitches may happen!)");
        final CheckBox resOpt = new CheckBox();
        resOpt.setSelected(false);
        final Label difLabel = new Label("Difficulty Level");
        final ChoiceBox<GameDifficult> difOpt = new ChoiceBox<>();
        difOpt.getItems().addAll(GameDifficult.values());
        final Label fpsLabel = new Label("FPS");
        final ChoiceBox<Integer> fpsOpt = new ChoiceBox<>();
        fpsOpt.getItems().addAll(60, 30);
        final Button save = new Button("SAVE");
        mainPane.setTop(title);
        mainPane.setCenter(pane);
        BorderPane.setAlignment(title, Pos.CENTER);
        title.setId("title-label");
        pane.setId("optionPane");
        difOpt.getSelectionModel().select(Constants.DIFF_DEFAULT);
        fpsOpt.getSelectionModel().select(fpsOpt.getItems().get(fpsOpt.getItems().indexOf(Constants.FPS_DEFAULT)));
        pane.setAlignment(Pos.CENTER); 
        pane.add(resLabel, 0, 0);
        pane.add(resOpt, 2, 0);
        pane.add(difLabel, 0, 1);
        pane.add(difOpt, 2, 1);
        pane.add(fpsLabel, 0, 2);
        pane.add(fpsOpt, 2, 2);
        pane.add(back, 0, 4);
        pane.add(save, 2, 4);
        GridPane.setHalignment(resOpt, HPos.RIGHT);
        GridPane.setHalignment(difOpt, HPos.RIGHT);
        GridPane.setHalignment(fpsOpt, HPos.RIGHT);
        resOpt.setSelected(resizable);
       // pane.setHgap(10);
        //pane.setVgap(20);
        back.setOnAction(e -> view.changeScene(ViewImpl.GameScreen.MAINMENU));
        save.setOnAction(e -> {
            if (difOpt.getSelectionModel().getSelectedItem() != null) {
                view.getController().setDifficult(difOpt.getSelectionModel().getSelectedItem());
            }
            if (fpsOpt.getSelectionModel().getSelectedItem() != null) {
                view.getController().setFPS(fpsOpt.getSelectionModel().getSelectedItem());
            }
            view.setResizable(resizable);
        });
        resOpt.selectedProperty().addListener(e -> {
            resizable = !resizable;
            view.setResizable(resizable);
        });
}

    @Override
    public void initialize() {   }
}
