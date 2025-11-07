package ushtrime;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.*;
import java.awt.event.*;

public class ush18042024A {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame();
		frame.setBackground(Color.white);
//		JLabel label= new JLabel("Zero One and Two");
//		label.setSize(100,100);
//		label.setBackground(Color.cyan);
//		label.setForeground(Color.black);
		//frame.add(label);
		//label.setOpaque(true);
		 JButton button0 = new JButton("Zero"); 
	        JButton button1 = new JButton("One"); 
	        JButton button2 = new JButton("Two"); 
//	        button0.setBackground(Color.blue);
//	        button1.setBackground(Color.red);
//	        button2.setBackground(Color.green);
//	        
	        frame.add(button0);
	        frame.add(button1);
	        frame.add(button2);
		 
		JTextField text= new JTextField(20);
		//JComboBox<String> radiobut= new JComboBox<String>();
//		radiobut.addItem("Viti1");
//		radiobut.addItem("Viti2");
//		radiobut.addItem("Viti3");
		text.getText();
		JButton button = new JButton("Shfaq Dialogun"); 
		button0.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
                // Show a message dialog when the button is clicked
                //JOptionPane.showMessageDialog(frame,text.getText());
				text.setText(button0.getText());
            }
        });
		button1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
                // Show a message dialog when the button is clicked
                //JOptionPane.showMessageDialog(frame,text.getText());
				text.setText(button1.getText());
            }
        });
		button2.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
                // Show a message dialog when the button is clicked
                //JOptionPane.showMessageDialog(frame,text.getText());
				text.setText(button2.getText());
            }
        });
	   frame.add(button);
	   //frame.add(radiobut);
	   frame.add(text);
		
		

		frame.setSize(400, 400);
		frame.setLayout(new FlowLayout());
		frame.setVisible(true);
		// frame.pack();

	}

}
