import app_runner.Swing;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()-> {
           Swing swing = new Swing();
           swing.setVisible(true);
        });
    }
}