import app_runner.MovingAnimation;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String path = "/home/ahmed-wael/ITI/Courses/Java Core/Labs/Moving Animation/src/soccer-ball.png";

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Moving Animation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setResizable(true);

            frame.add(new MovingAnimation(path));

            frame.setVisible(true);
        });
    }

}