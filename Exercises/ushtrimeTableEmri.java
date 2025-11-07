package ushtrime;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ushtrimeTableEmri {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame();
		frame.setBackground(Color.white);
		DefaultTableModel model=new DefaultTableModel (); 
	
		model.addColumn("Emri");
	    model.addColumn("Mbiemri");
	   model.addRow(new Object[] {"John"," Doe"});
//me i shtu n emenyre dinamike dmth me jOption Pane input dialog
        JTable table= new JTable(model);
        
		JTextField text = new JTextField(20);

		JButton button = new JButton("Shto rreshtin");
		button.setBounds(300,200,95,35);

		frame.add(button);
		frame.add(new JScrollPane(table));
		//frame.add(text);
  

		frame.setSize(400, 400);
		frame.setLayout(new FlowLayout());
		frame.setVisible(true);

	}

}
