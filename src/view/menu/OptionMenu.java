package view.menu;

import java.util.Timer;
import java.util.TimerTask;

import controller.GameDifficult;
import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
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
        final Label saved = new Label("SAVED");
        final Label title = new Label("OPTIONS");
        final Button back = new Button("MENU");
        final Label resLabel = new Label("Resizable Window");
        final CheckBox resOpt = new CheckBox();
        resOpt.setSelected(false);
        final Label difLabel = new Label("Difficulty Level");
        final ChoiceBox<GameDifficult> difOpt = new ChoiceBox<>();
        difOpt.getItems().addAll(GameDifficult.values());
        final Label fpsLabel = new Label("FPS");
        final ChoiceBox<Integer> fpsOpt = new ChoiceBox<>();
        fpsOpt.getItems().addAll(60, 30, 15);
        final Button save = new Button("SAVE");
        DoubleProperty fontSize = new SimpleDoubleProperty(this.widthProperty().divide(28.0).get());
        pane.styleProperty().bind(Bindings.format("-fx-font-size: %.2fpt;", fontSize));
        back.prefWidthProperty().bind(this.widthProperty().divide(4.0));
        save.prefWidthProperty().bind(this.widthProperty().divide(4.0));
        resLabel.prefWidthProperty().bind(this.widthProperty().divide(2.0));
        resOpt.prefWidthProperty().bind(this.widthProperty().divide(6.5));
        difLabel.prefWidthProperty().bind(this.widthProperty().divide(2.0));
        difOpt.prefWidthProperty().bind(this.widthProperty().divide(6.5));
        fpsLabel.prefWidthProperty().bind(this.widthProperty().divide(2.0));
        fpsOpt.prefWidthProperty().bind(this.widthProperty().divide(6.5));
        pane.hgapProperty().bind(this.widthProperty().divide(10));
        pane.vgapProperty().bind(this.heightProperty().divide(20));
        title.styleProperty().bind(Bindings.format("-fx-font-size: %.2fpt;", this.widthProperty().divide(6)));
        mainPane.setTop(title);
        mainPane.setCenter(pane);
        BorderPane.setAlignment(title, Pos.CENTER);
        title.setId("title-label");
        pane.setId("optionPane");
        difOpt.getSelectionModel().select(Constants.DIFF_DEFAULT);
        fpsOpt.getSelectionModel().select(fpsOpt.getItems().get(fpsOpt.getItems().indexOf(Constants.FPS_DEFAULT)));
        pane.setAlignment(Pos.CENTER); 
        pane.add(resLabel, 0, 0);
        pane.add(resOpt, 1, 0);
        pane.add(difLabel, 0, 1);
        pane.add(difOpt, 1, 1);
        pane.add(fpsLabel, 0, 2);
        pane.add(fpsOpt, 1, 2);
        pane.add(back, 0, 4);
        pane.add(save, 1, 4);
        pane.add(saved, 1, 6);
        GridPane.setHalignment(resOpt, HPos.RIGHT);
        GridPane.setHalignment(difOpt, HPos.RIGHT);
        GridPane.setHalignment(fpsOpt, HPos.RIGHT);
        resOpt.setSelected(resizable);
        saved.setVisible(false);
        back.setOnAction(e -> {
            view.changeScene(ViewImpl.GameScreen.MAINMENU);
            saved.setVisible(false);
        });
        save.setOnAction(e -> {
            if (difOpt.getSelectionModel().getSelectedItem() != null) {
                view.getController().setDifficult(difOpt.getSelectionModel().getSelectedItem());
            }
            if (fpsOpt.getSelectionModel().getSelectedItem() != null) {
                view.getController().setFPS(fpsOpt.getSelectionModel().getSelectedItem());
            }
            view.setResizable(resizable);
            saved.setVisible(true);
        });
        resOpt.selectedProperty().addListener(e -> {
            resizable = !resizable;
            view.setResizable(resizable);
        });
}

    @Override
    public void initialize() { }
}
