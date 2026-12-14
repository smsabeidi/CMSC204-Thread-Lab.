import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.OverlayLayout;
import javax.swing.SwingUtilities;

public class CarFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame();
            frame.setSize(300, 400);
            frame.setTitle("Cars");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel panel = new JPanel() {
                public boolean isOptimizedDrawingEnabled() {
                    return false;
                }
            };
            panel.setLayout(new OverlayLayout(panel));
            frame.setContentPane(panel);

            CarQueue carQueue = new CarQueue();
            CarPanel component = new CarPanel(0, 0, 1, carQueue);
            CarPanel component1 = new CarPanel(80, 100, 2, carQueue);
            CarPanel component2 = new CarPanel(30, 200, 3, carQueue);

            panel.add(component);
            panel.add(component1);
            panel.add(component2);
            frame.setVisible(true);

            carQueue.addToQueue();
            component.startAnimation();
            component1.startAnimation();
            component2.startAnimation();
        });
    }
}
