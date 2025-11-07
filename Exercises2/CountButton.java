package ushtrimeKoll2;

import java.awt.Frame;
import java.awt.event.*;
import javax.swing.*;

/** Definon nje kontrollues butoni. */
public class CountButton extends JButton implements ActionListener {
	private Frame view;
	private Counter model;

	/**
	 * Nderton kontrolluesin.
	 * 
	 * @param l - mbishkrimi ne butonin
	 * @param m - objekti model
	 * @param v - objekti view
	 */
	public CountButton(String l, Counter m, Frame v) {
		super(l);
		view = v;
		model = m;
		addActionListener(this);
	}

	/**
	 * Perpunon nje ngjarje aksion -- shtypje butoni.
	 * 
	 * @param e - ngjarja aksion
	 */
	public void actionPerformed(ActionEvent e) {
		model.increment();
		view.update(null);
	}
}
