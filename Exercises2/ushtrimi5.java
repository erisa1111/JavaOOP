package ushtrimeKoll2;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class ushtrimi5 {
	public static void main(String [] args) {
		JFrame frame = new JFrame();
		JButton errorbutton = new JButton(" triger error");
		errorbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showConfirmDialog(errorbutton, "An error occurred!","Error", 0);
			}
		});
		frame.getContentPane().add(errorbutton, BorderLayout.CENTER);
		frame.setSize(400,300);
		frame.setVisible(true);	
		
	}
}
