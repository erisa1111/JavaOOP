package ushtrimeKoll2;

import java.awt.*;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class ushtrime12 implements KeyListener {
	JLabel label= new JLabel();
	public ushtrime12() {
		JFrame frame = new JFrame();
		//JLabel label= new JLabel();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setTitle("Keyboard movements");
		frame.addKeyListener(this);
		label.setHorizontalAlignment(SwingConstants.CENTER);
		frame.setSize(400,400);
		frame.add(label);
		frame.setVisible(true);
	}
	
	public static void main(String [] args) {
		new ushtrime12();
	} 
	

	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		//label.setText("Keyboard is typed!");
	}

	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		char c = e.getKeyChar();
		label.setText("Keyboard is pressed! "+ c);
	}

	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		label.setText("keyboard is released");
		
	}

}
