package com.manager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * A panel that allows the user to draw their signature.
 */
public class SignaturePanelFM extends JPanel {

    private BufferedImage signatureImage;
    private Graphics2D g2;
    private int prevX, prevY;

    public SignaturePanelFM() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
        setPreferredSize(new Dimension(200, 80)); // or set your own preferred size

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                prevX = e.getX();
                prevY = e.getY();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                if (g2 != null) {
                    g2.drawLine(prevX, prevY, x, y);
                    repaint();
                    prevX = x;
                    prevY = y;
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (signatureImage == null) {
            signatureImage = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
            g2 = signatureImage.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setStroke(new BasicStroke(2));
            g2.setPaint(Color.BLACK);
        }
        g.drawImage(signatureImage, 0, 0, null);
    }

    // Clear the signature
    public void clear() {
        if (g2 != null) {
            g2.setPaint(Color.WHITE);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setPaint(Color.BLACK);
            repaint();
        }
    }

    // Export signature image
    public BufferedImage getSignatureImage() {
        return signatureImage;
    }

    // Save to file (optional)
    public void saveToFile(File file) throws IOException {
        if (signatureImage != null) {
            javax.imageio.ImageIO.write(signatureImage, "PNG", file);
        }
    }
}
