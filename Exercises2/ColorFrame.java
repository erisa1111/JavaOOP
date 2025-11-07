package ushtrimeKoll2;

import javax.swing.*;
import java.awt.*;

public class ColorFrame extends JFrame {
	private String[] model = { "Kuq", "Kalter", "Verdh" , "Gjelbert"};
	private JList list = new JList(model);

	public ColorFrame() {
		Container cp = getContentPane();
		cp.setLayout(new FlowLayout());
		cp.add(list);
		ColorButton button = new ColorButton("Ngjyros", this);
		cp.add(button);
		setTitle("Prapavija");
		pack();
		setVisible(true);
	}

	public void update() {
		int i = list.getSelectedIndex();
		if(i !=(-1)) {
		String s = model[i];
		Container cp = getContentPane();
		if (s.equals("Kuq")) {
			cp.setBackground(Color.red);
		} else if (s.equals("Kalter")) {
			cp.setBackground(Color.blue);
		} else if (s.equals("Verdh")) {
			cp.setBackground(Color.yellow);
		}
		else if(s.equals("Gjelbert")) {
			cp.setBackground(Color.green);
		};
		}
	}
}
