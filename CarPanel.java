import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;
import javax.swing.SwingUtilities;

public class CarPanel extends JComponent {
    private Car car1;
    private int x, y, delay;
    private CarQueue carQueue;
    private int direction;

    CarPanel(int x1, int y1, int d, CarQueue queue) {
        delay = d;
        x = x1;
        y = y1;
        car1 = new Car(x, y, this);
        carQueue = queue;
        setOpaque(false);
    }

    public void startAnimation() {
        class AnimationRunnable implements Runnable {
            public void run() {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        int nextDirection = carQueue.deleteQueue();
                        SwingUtilities.invokeLater(() -> moveCar(nextDirection));
                        Thread.sleep(delay * 100);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        Runnable r = new AnimationRunnable();
        Thread t = new Thread(r);
        t.start();
    }

    private void moveCar(int nextDirection) {
        direction = nextDirection;
        int maxX = Math.max(0, getWidth() - 61);
        int maxY = Math.max(0, getHeight() - 31);
        int step = 10;

        // Keep the entire car inside the panel.
        x = Math.max(0, Math.min(x, maxX));
        y = Math.max(0, Math.min(y, maxY));

        switch (direction) {
            case 0:
                if (y - step < 0) {
                    direction = 1;
                    y += step;
                } else {
                    y -= step;
                }
                break;
            case 1:
                if (y + step > maxY) {
                    direction = 0;
                    y -= step;
                } else {
                    y += step;
                }
                break;
            case 2:
                if (x + step > maxX) {
                    direction = 3;
                    x -= step;
                } else {
                    x += step;
                }
                break;
            case 3:
                if (x - step < 0) {
                    direction = 2;
                    x += step;
                } else {
                    x -= step;
                }
                break;
        }

        x = Math.max(0, Math.min(x, maxX));
        y = Math.max(0, Math.min(y, maxY));
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        car1.draw(g2, x, y);
    }
}
