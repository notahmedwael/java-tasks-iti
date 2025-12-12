package app_runner;

import javax.swing.*;
import java.awt.*;

public class BouncingImage {
    private final Image image;
    private int x, y;
    private int dx = 4, dy = 4;
    private final int width, height;

    public BouncingImage(String path) {
        ImageIcon icon = new ImageIcon(path);
        image = icon.getImage();
        width = icon.getIconWidth();
        height = icon.getIconHeight();
        x = 0;
        y = 0;
    }

    public void move(Rectangle bounds) {
        if (x < 0) x = 0;
        if (y < 0) y = 0;

        x += dx;
        y += dy;

        if (x + width > bounds.width) {
            x = bounds.width - width;
            dx = -dx;
        } else if (x < 0) {
            x = 0;
            dx = -dx;
        }

        if (y + height > bounds.height) {
            y = bounds.height - height;
            dy = -dy;
        } else if (y < 0) {
            y = 0;
            dy = -dy;
        }
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, null);
    }
}
