import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class Chapter2 extends Applet implements Runnable {
    private Thread thread;
    private boolean running = false;
    private int x = 50, y = 50;       // Ball position
    private int dx = 4, dy = 4;       // Ball speed and direction
    private final int DIAMETER = 40;  // Ball size

    @Override
    public void init() {
        setSize(400, 300);
        setBackground(Color.BLACK);
    }

    @Override
    public void start() {
        if (thread == null) {
            running = true;
            thread = new Thread(this);
            thread.start();
        }
    }

    @Override
    public void stop() {
        running = false;
        thread = null;
    }

    @Override
    public void run() {
        while (running) {
            x += dx;
            y += dy;

            // Bounce off walls
            if (x < 0  x + DIAMETER > getWidth()) dx = -dx;
            if (y < 0  y + DIAMETER > getHeight()) dy = -dy;

            repaint();

            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, DIAMETER, DIAMETER);

        g.setColor(Color.WHITE);
        g.drawString("Simple Bouncing Ball Game - Chapter2", 10, 20);
    }
}