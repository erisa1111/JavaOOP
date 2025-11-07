package ushtrime;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class usht18042024 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        JFrame frame= new JFrame();
        JButton button0 = new JButton("Zero"); 
        JButton button1 = new JButton("One"); 
        JButton button2 = new JButton("Two"); 
        
//        button0.setBounds(50,100,95,30);
//        button1.setBounds(150,100,95,30);
//        button2.setBounds(250,100,95,30);
        frame.setBackground(Color.white);
        button0.setBackground(Color.blue);
        button1.setBackground(Color.red);
        button2.setBackground(Color.green);
//        
        frame.add(button0);
        frame.add(button1);
        frame.add(button2);
        
        frame.setSize(400,400);
        frame.setLayout(new FlowLayout());
        frame.setVisible(true);
        //frame.pack();
        
        
	}

}
