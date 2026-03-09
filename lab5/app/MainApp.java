package app;

import javax.swing.*;

public class MainApp extends JFrame {

    public MainApp() {

        setTitle("Simple App");
        setSize(500, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        // Version 1 → Date
        // add(new DatePanel());

        // Version 2 → Marquee
        // add(new MarqueePanel());

        // Version 3 → Bouncing Ball
        add(new BallPanel());

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainApp();
    }
}
