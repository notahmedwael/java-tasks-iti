package app_runner;

import javax.swing.*;
import java.awt.*;

public class MovingAnimation extends JPanel implements Runnable {

    private final BouncingImage image;

    public MovingAnimation(String imagePath) {
        setBackground(Color.DARK_GRAY);
        image = new BouncingImage(imagePath);

        Thread t = new Thread(this);
        t.setDaemon(true);
        t.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        image.draw(g);
    }

    @Override
    public void run() {
        while (true) {
            image.move(getBounds());
            repaint();

            try {
                Thread.sleep(20); // controls speed
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
