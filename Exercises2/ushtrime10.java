package ushtrimeKoll2;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class ushtrime10 {
	public static void main(String [] args) {
		// Create the main frame
        JFrame frame = new JFrame("Custom Border Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Create a panel with custom border
        JPanel panel = new JPanel();
        panel.setBorder(new DashedBorder(Color.BLUE, 2, 5, 2, true));
        panel.setLayout(new FlowLayout());
        panel.add(new JLabel("Custom Border Example"));

        // Add components to the panel
        panel.add(new JButton("Button 1"));
        panel.add(new JButton("Button 2"));
        panel.add(new JButton("Button 3"));

        // Add panel to the frame
        frame.add(panel);

        // Set the frame visible
        frame.setVisible(true);
    }

    // Custom Border class
    static class DashedBorder implements Border {
        private Color color;
        private int thickness;
        private int dashLength;
        private int gapLength;
        private boolean roundedCorners;

        public DashedBorder(Color color, int thickness, int dashLength, int gapLength, boolean roundedCorners) {
            this.color = color;
            this.thickness = thickness;
            this.dashLength = dashLength;
            this.gapLength = gapLength;
            this.roundedCorners = roundedCorners;
        }
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();

            g2d.setColor(color);
            g2d.setStroke(new BasicStroke(thickness, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 0, new float[]{dashLength, gapLength}, 0));

            if (roundedCorners) {
                g2d.drawRoundRect(x, y, width - 1, height - 1, 10, 10);
            } else {
                g2d.drawRect(x, y, width - 1, height - 1);
            }

            g2d.dispose();
        }

    
        public Insets getBorderInsets(Component c) {
            return new Insets(thickness, thickness, thickness, thickness);
        }

        public boolean isBorderOpaque() {
            return true;
        }
    }
}