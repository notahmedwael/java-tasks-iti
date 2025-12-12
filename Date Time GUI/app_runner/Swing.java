package app_runner;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class Swing extends JFrame implements Runnable{
    private final JLabel textLabel = new JLabel();

    public Swing(){
        super("Date & Time GUI Application");


        textLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        textLabel.setForeground(Color.CYAN);
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setVerticalAlignment(JLabel.CENTER);
        textLabel.setOpaque(true);
        textLabel.setBackground(Color.DARK_GRAY);


        add(textLabel);


        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int)(screen.width * 0.5);
        int height = (int)(screen.height * 0.4);

        setSize(width, height);
        setLocationRelativeTo(null);



        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Thread t = new Thread(this);
        t.start();
    }

    public void run(){
        while(true){

            Date date = new Date();

            SwingUtilities.invokeLater(() -> textLabel.setText(date.toString()));

            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
