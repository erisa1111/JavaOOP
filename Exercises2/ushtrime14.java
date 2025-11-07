package ushtrimeKoll2;
import java.awt.*;
import javax.swing.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
//detyra tjeter ka qene e ngjashme vetem me FocusListener 
public class ushtrime14 implements WindowListener{
	JLabel label = new JLabel();
	public ushtrime14() {
		JFrame frame = new JFrame();
		frame.addWindowListener(this);
		label.setHorizontalAlignment(SwingConstants.CENTER);
		frame.add(label);
		frame.setSize(400,400);
		frame.setVisible(true);
	}
	public static void main(String [] args) {
		new ushtrime14();
	}


	public void windowOpened(WindowEvent e) {
		// TODO Auto-generated method stub
		label.setText("window is opened!");
		System.out.println("window is opened");
		
	}

	public void windowClosing(WindowEvent e) {
		// TODO Auto-generated method stub
		label.setText("window is closing!");
		System.out.println("window is closing");
		
	}


	public void windowClosed(WindowEvent e) {
		// TODO Auto-generated method stub
		label.setText("window is closed!");
		System.out.println("window is closed");
		
	}

	public void windowIconified(WindowEvent e) {
		// TODO Auto-generated method stub
		label.setText("window/ iconField!");
		System.out.println("window is minimized");
		
	}

	public void windowDeiconified(WindowEvent e) {
		// TODO Auto-generated method stub
		label.setText("window / deicon field");
		System.out.println("window rereleased ");
		
	}

	public void windowActivated(WindowEvent e) {
		// TODO Auto-generated method stub
		label.setText("window is activated");
		System.out.println("window is activated");
		
	}

	public void windowDeactivated(WindowEvent e) {
		// TODO Auto-generated method stub
		label.setText("window is deactivated");
		System.out.println("window is deactivated");
		
	}

}
