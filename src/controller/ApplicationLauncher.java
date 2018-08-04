package controller;

import javafx.application.Application;
import view.View;

/**
 * App launcher.
 */
public class ApplicationLauncher {

    /**
     * Starts the application.
     * @param args additional command-line arguments
     */
    public static void main(final String[] args) {
        Application.launch(View.class);
    }
}
