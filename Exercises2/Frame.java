package ushtrimeKoll2;

import java.awt.*;
import javax.swing.*;

/**
 * Nje kornize labela e se ciles afishon sa here eshte shtypur butoni i
 * saj.
 */
public class Frame extends JFrame {
	private Counter count;
	private JLabel label = new JLabel("Numri = 0");

	/**
	 * Krijon kornize me labele dhe buton.
	 * 
	 * @param c - objekti model, numerues
	 */
	public Frame(Counter c) {
		count = c;
		Container cp = getContentPane();
		cp.setLayout(new FlowLayout());
		cp.add(label);
		cp.add(new CountButton("OK", count, this));
		setTitle("Korniza per numerim");
		pack();
		setVisible(true);
	}

	public void update() {
		label.setText("Numri = " + count.countOf());
	}
}