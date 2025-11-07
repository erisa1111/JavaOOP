package ushtrimeKoll2;
import java.awt.*;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ushtrimi6 {
	public static void main(String [] args) {
		JFrame frame = new JFrame();
		JPanel border = new JPanel(new BorderLayout());
		JPanel flow = new JPanel(new FlowLayout());
		JPanel grid = new JPanel(new GridLayout(2,2));
		
		JButton north = new JButton("North");
		JButton south = new JButton("South");
		JButton center = new JButton("Center");
		JButton east = new JButton("East");
		JButton west = new JButton("West");
		
		JButton button1 = new JButton("button1");
		JButton button2 = new JButton("button2");
		
		JButton button3 = new JButton("button1");
		JButton button4 = new JButton("button2");
		JButton button5 = new JButton("button3");
		JButton button6 = new JButton("button4");
		
		JLabel label = new JLabel("label 1");
		JTextField textfield = new JTextField(10);
		
		
		border.add(north, BorderLayout.NORTH);
		border.add(south, BorderLayout.SOUTH);
		border.add(center, BorderLayout.CENTER);
		border.add(east, BorderLayout.EAST);
		border.add(west, BorderLayout.WEST);
		
		flow.add(label);
		flow.add(textfield);
		flow.add(button1);
		flow.add(button2);
		
		
		grid.add(button3);
		grid.add(button4);
		grid.add(button5);
		grid.add(button6);
		
		frame.add(border, BorderLayout.NORTH);
		frame.add(flow, BorderLayout.CENTER);
		frame.add(grid, BorderLayout.SOUTH);
		
		frame.setSize(400,300);
		frame.setVisible(true);
		
		
	}

}
