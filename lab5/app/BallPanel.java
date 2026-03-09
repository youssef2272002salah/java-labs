package app;

import javax.swing.*;
import java.awt.*;

public class BallPanel extends JPanel implements Runnable {

    private int x = 0;       // x position of the ball
    private int y = 50;      // y position of the ball (fixed)
    private int diameter = 20; // size of the ball

    public BallPanel() {
        setBackground(Color.cyan);
        new Thread(this).start(); // start moving the ball
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.red); // ball color
        g.fillOval(x, y, diameter, diameter); // draw the ball
    }

    @Override
    public void run() {
        while (true) {
            x++; // move ball horizontally
            if (x > getWidth()) { // reset when off screen
                x = -diameter;   // start just outside left
            }

            y++; // move ball vertically
            if (y > getHeight()) { // reset when off screen
                y = -diameter;   // start just above top
            }

            repaint();
            try {
                Thread.sleep(20); // smooth movement
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bouncing Ball");
        frame.setSize(400, 150);
        // when i close the frame, the program will exit
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new BallPanel());
        frame.setVisible(true);
    }
}
