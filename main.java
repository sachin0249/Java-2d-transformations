import javax.swing.*;
import java.awt.*;

class Transform2D {
    int[] x, y;
    int n;

    // Constructor
    Transform2D(int[] x, int[] y, int n) {
        this.x = x;
        this.y = y;
        this.n = n;
    }

    // Draw polygon
    void draw(Graphics g) {
        g.drawPolygon(x, y, n);
    }

    // Translation
    void transform(int tx, int ty) {
        for (int i = 0; i < n; i++) {
            x[i] += tx;
            y[i] += ty;
        }
    }

    // Scaling (overloaded)
    void transform(double sx, double sy) {
        for (int i = 0; i < n; i++) {
            x[i] *= sx;
            y[i] *= sy;
        }
    }

    // Rotation about origin (overloaded)
    void transform(double angle) {
        double rad = Math.toRadians(angle);
        for (int i = 0; i < n; i++) {
            int xNew = (int)(x[i] * Math.cos(rad) - y[i] * Math.sin(rad));
            int yNew = (int)(x[i] * Math.sin(rad) + y[i] * Math.cos(rad));
            x[i] = xNew;
            y[i] = yNew;
        }
    }

    // Reflection (overloaded)
    void transform(String axis) {
        for (int i = 0; i < n; i++) {
            if (axis.equals("x")) y[i] = -y[i];
            else if (axis.equals("y")) x[i] = -x[i];
        }
    }

    // Shearing (overloaded)
    void transform(double shx, double shy, boolean shear) {
        for (int i = 0; i < n; i++) {
            int xNew = (int)(x[i] + shx * y[i]);
            int yNew = (int)(y[i] + shy * x[i]);
            x[i] = xNew;
            y[i] = yNew;
        }
    }
}

class TransformDemo extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int[] x = {100, 150, 200, 150};
        int[] y = {100, 50, 100, 150};

        Transform2D obj = new Transform2D(x, y, x.length);

        g.setColor(Color.BLACK);
        obj.draw(g); // Original

        // Apply transformations
        obj.transform(50, 50);        // Translation
        obj.transform(1.5, 1.5);      // Scaling
        obj.transform(30);            // Rotation
        obj.transform("x");           // Reflection
        obj.transform(0.5, 0, true);  // Shearing

        g.setColor(Color.RED);
        obj.draw(g); // Transformed
    }
}

public class TransformationsDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Transformations");
        TransformDemo panel = new TransformDemo();

        frame.add(panel);
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
