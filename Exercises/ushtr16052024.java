package ushtrime;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class ushtr16052024 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame();
		JFrame frame1;
		frame.setBackground(Color.white);
		//frame.setLayout(new BorderLayout());
		
		 JPanel mainPanel = new
				 
				 
				 JPanel(new BorderLayout());

	        // Create the sub-panel with a fixed height
	        JPanel borderPanel = new JPanel(new BorderLayout()) {
	            @Override
	            public Dimension getPreferredSize() {
	                return new Dimension(400, 80);
	            }
	        };
	        
	        JPanel flowPanel = new JPanel(new FlowLayout()) {
	            @Override
	            public Dimension getPreferredSize() {
	                return new Dimension(400, 200);
	            }
	        };
	        
	        JPanel gridPanel = new JPanel(new GridLayout(1,2)) {
	            @Override
	            public Dimension getPreferredSize() {
	                return new Dimension(400, 50);
	            }
	        };
		//frame.setLayout(new FlowLayout());
		//frame.setLayout(new GridLayout(2,1));
		
		JButton button1= new JButton("North");
		JButton button2= new JButton("South");
		JButton button3= new JButton("East");
		JButton button4= new JButton("Center");
		JButton button5= new JButton("West");
		
		
		JButton buttonflow= new JButton("flow");
		
		JButton buttonGrid= new JButton("grid");
		
		
		borderPanel.add(button1, BorderLayout.NORTH);
		borderPanel.add(button2, BorderLayout.SOUTH);
		borderPanel.add(button3, BorderLayout.EAST);
		borderPanel.add(button4, BorderLayout.CENTER);
		borderPanel.add(button5, BorderLayout.WEST);
		
		flowPanel.add(buttonflow);
		gridPanel.add(buttonGrid);
		
		//frame.setLayout(new FlowLayout());
		 mainPanel.add(borderPanel, BorderLayout.NORTH);
		 mainPanel.add(flowPanel,BorderLayout.CENTER);
		 mainPanel.add(gridPanel,BorderLayout.SOUTH);
		 
		 frame.add(mainPanel);
		 

		frame.setSize(400, 400);
		frame.setVisible(true);

	}

}
