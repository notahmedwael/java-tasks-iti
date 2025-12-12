import app_runner.MovingText;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()-> {
            MovingText movingText = new MovingText();
            movingText.setVisible(true);
        });
    }
}