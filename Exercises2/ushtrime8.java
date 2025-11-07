package ushtrimeKoll2;

import java.awt.*;
import javax.swing.*;

public class ushtrime8 {
	public static void main(String [] args) {
		JFrame frame = new JFrame();
		JPanel main = new JPanel(new BorderLayout());
		JPanel panel1 = new JPanel();
		JPanel panel2 = new JPanel(new GridLayout(2,2));
		JPanel panel3 = new JPanel();
		
		JLabel label1 = new JLabel("hello world");
		JTextField text = new JTextField(10);
		JButton buttonTop = new JButton("button");
		
		JButton button1= new JButton("button1");
		JButton button2= new JButton("button2");
		JButton button3= new JButton("button3");
		JButton button4= new JButton("button4");
		
		JCheckBox box1 = new JCheckBox("CheckBox 1");
		JCheckBox box2 = new JCheckBox("CheckBox 2");
		
		
		panel1.add(label1);
		panel1.add(text);
		panel1.add(buttonTop);
		
		panel2.add(button1);
		panel2.add(button2);
		panel2.add(button3);
		panel2.add(button4);
		
		panel3.setLayout(new BorderLayout());
		panel3.add(Box.createVerticalStrut(20));
		panel3.add(box1);
		panel3.add(box2);
		
		
		main.add(panel1, BorderLayout.NORTH);
		main.add(panel2, BorderLayout.CENTER);
		main.add(panel3, BorderLayout.SOUTH);
		frame.add(main);
		frame.setSize(400,400);
		frame.setVisible(true);
	}

}
