package ushtrimeKoll2;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class ushtrime13 {
	public static void main (String [] args) {
		JFrame frame = new JFrame();
		frame.setLayout(new FlowLayout());
		JLabel label = new JLabel();
		
		JCheckBox box = new JCheckBox("checkbox");
		
		JRadioButton radio1 = new JRadioButton("radio 1");
		JRadioButton radio2 = new JRadioButton("radio 2");
		
		ButtonGroup radioButtonGroup = new  ButtonGroup();
		radioButtonGroup.add(radio1);
		radioButtonGroup.add(radio2);
		
		String [] options = {"option 1","option 2","option 3"};
		JComboBox comboBox = new JComboBox(options);
		
		box.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e ) {
				label.setText("Check box is selected!");
			}
		});
		
		radio1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e ) {
				label.setText("Radio 1 is selected!");
			}
		});
		radio2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e ) {
				label.setText("Radio 2 is selected!");
			}
		});
		
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String selected = (String)comboBox.getSelectedItem();
				if(selected.equals(options[0])) {
					label.setText(options[0]+" is selected!");
					
				}
				else if(selected.equals(options[1])) {
					label.setText(options[1]+" is selected!");
				}
				else if(selected.equals(options[2])) {
					label.setText(options[2]+" is selected!");
				}
			}
		});
		
		frame.add(label);
		frame.add(box);
		frame.add(radio1);
		frame.add(radio2);
		frame.add(comboBox);
		frame.setSize(400,400);
		frame.setVisible(true);
		
		
		
	}

}
