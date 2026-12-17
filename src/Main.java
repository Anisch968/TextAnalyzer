import javax.swing.SwingUtilities;

import controller.AnalyzerController;
import view.AnalyzerView;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            AnalyzerView view = new AnalyzerView();

            new AnalyzerController(view);

            view.setVisible(true);
        });
    }
}