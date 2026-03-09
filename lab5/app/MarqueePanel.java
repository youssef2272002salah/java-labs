package app;

import javax.swing.*;

public class MarqueePanel extends JPanel implements Runnable {

    private String message = "Scrolling ";
    private int x = 0; 

    public MarqueePanel() {
        setBackground(java.awt.Color.cyan); 
        new Thread(this).start(); // start movement
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        g.drawString(message, x, 50); // draw text at fixed y
    }

    @Override
    public void run() {
        while (true) {
            x++; // move text horizontally
            if (x > getWidth()) { // reset when off screen
                x = -100;
            }
            repaint();
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Marquee");
        frame.setSize(400, 100);
        // Add MarqueePanel obj to the frame
        frame.add(new MarqueePanel());
        frame.setVisible(true);
    }
}
