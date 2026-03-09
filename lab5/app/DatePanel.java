package app;

import javax.swing.*;
import java.awt.*;
import java.util.Date;


// runable interface to update the date every second to use run method 
// Java doesn’t support multiple inheritance. If you extend Thread, you cannot extend any other class.
public class DatePanel extends JPanel implements Runnable {

// constructor to make the background color and start the thread for updating the date
    public DatePanel() {
        setBackground(Color.cyan);

/**
You create an object of a class that implements Runnable.
new DatePanel()


When you call t.start(), the thread calls task.run() in parallel with the main thread.

*/


// You pass this Runnable object to a Thread constructor.
// this 

// Start a new thread to update the date every second
        Thread t = new Thread(this); 
        t.start(); // this call run method in the same class
    }

// paintComponent method to draw the current date on the panel
// this method is called when repaint() is called in the run method, it will update the date every second
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString(new Date().toString(), 50, 100); // Display date at fixed position
    }


// run method to continuously update the date every second
// runnable defines what code should execute on a separate thread.
    @Override
    public void run() {
        while (true) {
            // It calls repaint(), which triggers paintComponent().
            repaint();  
            try {
                Thread.sleep(1000); // Update every second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // For testing
    public static void main(String[] args) {
        // to make frame 
        JFrame frame = new JFrame("Date Example");
        frame.setSize(400, 200);

// to add the date panel to the frame
        frame.add(new DatePanel());

        // to visible the frame
        frame.setVisible(true);
    }
}
