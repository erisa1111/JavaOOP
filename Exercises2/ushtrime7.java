package ushtrimeKoll2;
import javax.swing.*;
import javax.swing.border.EtchedBorder;

import java.awt.*;

public class ushtrime7 {
	public static void main (String [] args) {
		JFrame frame = new JFrame();
		JPanel mainPanel = new JPanel(new BorderLayout());
		JPanel lineborder = new JPanel();
		JPanel titledborder = new JPanel();
		JPanel etchedborder = new JPanel();
		
		JButton button1= new JButton("button");
		JLabel label1= new JLabel("line border");
		lineborder.add(label1);
		lineborder.add(button1);
		lineborder.setBackground(new Color(246,194,236));
		
		
		JLabel label2 = new JLabel("etched border");
		JTextField text1 = new JTextField(10);
		etchedborder.add(label2);
		etchedborder.add(text1);
		etchedborder.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
		
		JLabel label3 = new JLabel("text field:");
		JTextField text2= new JTextField(10);
		titledborder.add(label3);
		titledborder.add(text2);
		titledborder.setBorder(BorderFactory.createTitledBorder("Titled Border"));
		
		
		mainPanel.add(lineborder, BorderLayout.NORTH);
		mainPanel.add(titledborder, BorderLayout.SOUTH);
		mainPanel.add(etchedborder, BorderLayout.CENTER);
		
		frame.add(mainPanel);
		frame.setSize(400,300);
		frame.setVisible(true);
		
	}

}
