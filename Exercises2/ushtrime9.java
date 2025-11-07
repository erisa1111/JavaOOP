package ushtrimeKoll2;
import javax.swing.*;
import javax.swing.border.EtchedBorder;

import java.awt.*;

public class ushtrime9 {
	public static void main(String[] args) {

		// Create the main frame
		JFrame frame = new JFrame("Resizable Panel Example");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// Create a panel with BorderLayout
		JPanel mainPanel = new JPanel(new BorderLayout());

		// Create a resizable panel
		JPanel resizablePanel = new JPanel() {
			@Override
			public Dimension getPreferredSize() {
				// Ensure that the panel expands to fill the available space
				return new Dimension(400, 300);
			}
		};
		resizablePanel.setBackground(Color.WHITE);

		// Add components to the resizable panel
		resizablePanel.add(new JLabel("Resizable Panel"), BorderLayout.CENTER);
		resizablePanel.add(new JButton("Button 1"), BorderLayout.NORTH);
		resizablePanel.add(new JButton("Button 2"), BorderLayout.SOUTH);
		resizablePanel.add(new JButton("Button 3"), BorderLayout.EAST);
		resizablePanel.add(new JButton("Button 4"), BorderLayout.WEST);

		// Add the resizable panel to the main panel
		mainPanel.add(resizablePanel, BorderLayout.CENTER);

		// Add the main panel to the frame
		frame.add(mainPanel);

		// Add a component listener to the frame to handle resizing events
		frame.addComponentListener(new java.awt.event.ComponentAdapter() {
			@Override
			public void componentResized(java.awt.event.ComponentEvent evt) {
				// Resize the resizable panel dynamically based on the window size
				int width = frame.getContentPane().getWidth();
				int height = frame.getContentPane().getHeight();
				resizablePanel.setPreferredSize(new Dimension(width, height));
				resizablePanel.revalidate();
			}
		});

		// Set the frame size and make it visible
		frame.setSize(600, 400);
		frame.setVisible(true);
	}
}