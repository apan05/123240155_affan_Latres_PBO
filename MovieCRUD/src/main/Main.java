package main;

import controller.MovieController;
import view.MovieView;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MovieView       view       = new MovieView();
            MovieController controller = new MovieController(view);
            view.setVisible(true);
        });
    }
}