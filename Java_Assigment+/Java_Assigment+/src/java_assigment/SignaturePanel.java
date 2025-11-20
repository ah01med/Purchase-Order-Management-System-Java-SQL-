package java_assigment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SignaturePanel extends JPanel {
    private final ArrayList<Point> points = new ArrayList<>();

    public SignaturePanel() {
        setBackground(Color.WHITE); // You can set it to green if you want

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                points.add(e.getPoint());
                repaint();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                points.add(e.getPoint());
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 1; i < points.size(); i++) {
            Point p1 = points.get(i - 1);
            Point p2 = points.get(i);
            g.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
public boolean isEmpty() {
    return points == null || points.isEmpty();
}


    public void clearSignature() {
        points.clear();
        repaint();
    }
    
}
