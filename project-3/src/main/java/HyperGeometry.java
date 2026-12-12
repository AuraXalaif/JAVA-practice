import javax.swing.*;
import java.awt.*;

public class HyperGeometry extends JPanel {
    private String mode;
    private double angle = 0;

    public HyperGeometry(String mode) {
        this.mode = mode;
        if (mode.equals("tesseract")) {
            Timer timer = new Timer(50, e -> { angle += 0.05; repaint(); });
            timer.start();
        }
    }

    public static void showWindow(String mode) {
        JFrame frame = new JFrame(mode.equals("3dwave") ? "3D Wave Visualization" : "4D Tesseract Projection");
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(new HyperGeometry(mode));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.translate(getWidth() / 2, getHeight() / 2);
        this.setBackground(Color.BLACK);

        if (mode.equals("3dwave")) {
            g2d.setColor(Color.GREEN);
            for (double x = -15; x < 15; x += 0.5) {
                for (double y = -15; y < 15; y += 0.5) {
                    double z = Math.sin(x) * Math.cos(y);
                    int px = (int) ((x - y) * 15);
                    int py = (int) ((x + y) * 7.5 - z * 40);
                    g2d.fillOval(px, py, 3, 3);
                }
            }
        } else if (mode.equals("tesseract")) {
            drawHypercube(g2d, angle);
        }
    }

    private void drawHypercube(Graphics2D g2d, double theta) {
        int size = 150;
        int offset = (int) (Math.sin(theta) * 75);
        g2d.setColor(Color.GREEN);
        g2d.drawRect(-size/2 - offset, -size/2 - offset, size, size);
        g2d.drawRect(-size/2 + offset, -size/2 + offset, size, size);
        g2d.drawLine(-size/2 - offset, -size/2 - offset, -size/2 + offset, -size/2 + offset);
        g2d.drawLine(size/2 - offset, -size/2 - offset, size/2 + offset, -size/2 + offset);
        g2d.drawLine(-size/2 - offset, size/2 - offset, -size/2 + offset, size/2 + offset);
        g2d.drawLine(size/2 - offset, size/2 - offset, size/2 + offset, size/2 + offset);
        
        int size2 = 75;
        g2d.setColor(Color.CYAN);
        g2d.drawRect(-size2/2 - offset/2, -size2/2 - offset/2, size2, size2);
        g2d.drawRect(-size2/2 + offset/2, -size2/2 + offset/2, size2, size2);
        g2d.drawLine(-size2/2 - offset/2, -size2/2 - offset/2, -size2/2 + offset/2, -size2/2 + offset/2);
        g2d.drawLine(size2/2 - offset/2, -size2/2 - offset/2, size2/2 + offset/2, -size2/2 + offset/2);
        g2d.drawLine(-size2/2 - offset/2, size2/2 - offset/2, -size2/2 + offset/2, size2/2 + offset/2);
        g2d.drawLine(size2/2 - offset/2, size2/2 - offset/2, size2/2 + offset/2, size2/2 + offset/2);
        
        g2d.setColor(Color.WHITE);
        g2d.drawLine(-size/2 - offset, -size/2 - offset, -size2/2 - offset/2, -size2/2 - offset/2);
        g2d.drawLine(size/2 - offset, -size/2 - offset, size2/2 - offset/2, -size2/2 - offset/2);
        g2d.drawLine(-size/2 - offset, size/2 - offset, -size2/2 - offset/2, size2/2 - offset/2);
        g2d.drawLine(size/2 - offset, size/2 - offset, size2/2 - offset/2, size2/2 - offset/2);
        g2d.drawLine(-size/2 + offset, -size/2 + offset, -size2/2 + offset/2, -size2/2 + offset/2);
        g2d.drawLine(size/2 + offset, -size/2 + offset, size2/2 + offset/2, -size2/2 + offset/2);
        g2d.drawLine(-size/2 + offset, size/2 + offset, -size2/2 + offset/2, size2/2 + offset/2);
        g2d.drawLine(size/2 + offset, size/2 + offset, size2/2 + offset/2, size2/2 + offset/2);
    }
}