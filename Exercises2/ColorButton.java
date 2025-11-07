package ushtrimeKoll2;

import javax.swing.*;
import java.awt.event.*;

public class ColorButton extends JButton implements ActionListener {
	private ColorFrame frame;

	public ColorButton(String label, ColorFrame f) {
		super(label);
		frame = f;
		addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {
		frame.update();
	}
}
