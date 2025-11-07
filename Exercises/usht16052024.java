package ushtrime;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class usht16052024 {
	public static void main(String[] args) {
		JFrame frame = new JFrame();
		JFrame frame1;
		frame.setBackground(Color.white);
		//frame.setLayout(new BorderLayout());
		
		 JPanel mainPanel = new
				 
				 
				 JPanel(new BorderLayout());

	        // Create the sub-panel with a fixed height
	        JPanel flowPanel = new JPanel(new FlowLayout()) {
	            @Override
	            public Dimension getPreferredSize() {
	                return new Dimension(400, 80);
	            }
	        };
	        
	        JPanel gridPanel = new JPanel(new GridLayout(2,2)) {
	            @Override
	            public Dimension getPreferredSize() {
	                return new Dimension(400, 200);
	            }
	        };
	        
	        JPanel flow2Panel = new JPanel(new FlowLayout()) {
	            @Override
	            public Dimension getPreferredSize() {
	                return new Dimension(400, 50);
	            }
	        };
	        
	        JButton button1 = new JButton("Button 1");
	        JButton button2 = new JButton("Button 2");
	        JButton button3 = new JButton("Button 3");
	        JButton button4 = new JButton("Button 4");
	        
	        gridPanel.add(button1);
	        gridPanel.add(button2);
	        gridPanel.add(button3);
	        gridPanel.add(button4);
	        
	        JButton buttonflow= new JButton("flow");
	        
	        JButton button2flow= new JButton("flow2");
	        flowPanel.add(buttonflow);
	        flow2Panel.add(button2flow);
	        mainPanel.add(flowPanel,BorderLayout.NORTH);
	        mainPanel.add(gridPanel,BorderLayout.CENTER);
	        mainPanel.add(flow2Panel,BorderLayout.SOUTH);
	        
	        frame.add(mainPanel);
			 

			frame.setSize(400, 400);
			frame.setVisible(true);
	}

}
