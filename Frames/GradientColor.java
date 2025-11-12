package Frames;
import Classes.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class GradientColor extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int w = getWidth();
        int h = getHeight();
        Color startColor = new Color(136,85,210);
        Color endColor = new Color(136,85,210); 
        GradientPaint gp = new GradientPaint(0, 0, startColor, w, h, endColor);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }
}
