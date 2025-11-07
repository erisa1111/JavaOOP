package ushtrimeKoll2;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import javax.swing.*;

//text areas manipulation
public class ushtrimi1 {
	public static void main(String [] args) {
		JFrame frame= new JFrame("Text Area Manipulation");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JTextArea textarea= new JTextArea(10,30);
		
		JScrollPane scrollPane= new JScrollPane(textarea);
		
		JButton clear = new JButton("Clear");
		JButton copy= new JButton("Copy");
		JButton save = new JButton("Save");
		JButton paste = new JButton("Paste");
		
		
		//create functions for buttons
		clear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textarea.setText("");
				System.out.println("this text is cleared");
			}
		});
		
		copy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textarea.copy();
				System.out.println("hello this text is copied");
			}
		});
		paste.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//String text= textarea.copy();
				textarea.setText("");
			}
			
		});
		
		save.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveToFile(textarea.getText());
				System.out.println("this text is saved");
			}
		});
		//create panels for buttons
		
		JPanel buttonpanel= new JPanel();
		buttonpanel.add(clear);
		buttonpanel.add(copy);
		buttonpanel.add(save);
		
		frame.add(scrollPane,BorderLayout.CENTER);
		frame.add(buttonpanel, BorderLayout.SOUTH);
		
		frame.setSize(400,300);
		frame.setVisible(true);
	}
	
	public static void saveToFile(String text) {
		JFileChooser fileChooser = new JFileChooser();
		int result = fileChooser.showSaveDialog(null);
		if (result == JFileChooser.APPROVE_OPTION) {
			File file = fileChooser.getSelectedFile();
			try (PrintWriter writer = new PrintWriter(file)) {
				writer.println(text);
				JOptionPane.showMessageDialog(null, "Text saved to file: " + file.getAbsolutePath());
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, "Error saving text to file: " + e.getMessage(), "Error",
						JOptionPane.ERROR_MESSAGE);

			}
		}
	}
}


