package app_runner;

import javax.swing.*;
import java.awt.*;


public class MovingText extends JFrame implements Runnable {
    private final JLabel textLabel = new JLabel("JAVA WORLD");
    private int xPos = 0;

    public MovingText() {
        super("Moving Text");

        textLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        textLabel.setForeground(Color.CYAN);
        textLabel.setOpaque(true);
        textLabel.setBackground(Color.DARK_GRAY);

        setLayout(null);
        add(textLabel);

        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screen.width * 0.5);
        int height = (int) (screen.height * 0.4);
        setSize(width, height);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initial X position (start outside left)
        textLabel.setSize(textLabel.getPreferredSize());
        xPos = -textLabel.getWidth();

        int yPos = (getHeight() - textLabel.getHeight()) / 2;
        textLabel.setLocation(xPos, yPos);

        Thread t = new Thread(this);
        t.start();
    }

    @Override
    public void run() {
        int speed = 5;


        while (true) {

            xPos += speed;

            if(xPos > getWidth()){
                xPos = -textLabel.getWidth();
            }

            int finalXPos = xPos;
            int yPos =  (getHeight() - textLabel.getHeight()) / 2; // Keep it centered

            SwingUtilities.invokeLater(()-> textLabel.setLocation(finalXPos, yPos));

            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
