package ushtrimeKoll2;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.AbstractAction;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.text.DefaultEditorKit;

public class ushtrimi4 {

	public static void main(String args[]) {
		JFrame frame = new JFrame();
		JMenuBar menubar = new JMenuBar();
		JTextArea textarea = new JTextArea(10, 30);
		JPopupMenu popmenu = new JPopupMenu();
		// elementet ne menu bar
		JMenu file = new JMenu("file");
		JMenu edit = new JMenu("edit");
		JMenu view = new JMenu("view");
		// elementet e file
		JMenuItem open = new JMenuItem("open");
		JMenuItem save = new JMenuItem("save");
		JMenuItem exit = new JMenuItem("exit");
		// elementet e edit
		JMenuItem clear = new JMenuItem("clear");
		JMenuItem copy = new JMenuItem("copy");
		JMenuItem paste = new JMenuItem("paste");
		// elementet e view
		JMenuItem changeColor = new JMenuItem("change color");
		JMenuItem changeFont = new JMenuItem(" change font");
		JMenuItem cutMenuItem = new JMenuItem(new DefaultEditorKit.CutAction());
		JMenuItem copyMenuItem = new JMenuItem(new DefaultEditorKit.CopyAction());
		JMenuItem pasteMenuItem = new JMenuItem(new DefaultEditorKit.PasteAction());
		JMenuItem selectAllMenuItem = new JMenuItem(new AbstractAction("Select All") {
			@Override
			public void actionPerformed(ActionEvent e) {
				textarea.selectAll();
			}
		});
		popmenu.add(cutMenuItem);
		popmenu.add(copyMenuItem);
		popmenu.add(pasteMenuItem);
		popmenu.addSeparator();
		popmenu.add(selectAllMenuItem);
		// lets add actions to the menu elements of file/save/open/exit
		// open file action
		open.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				openFile();
			}
		});
		// save file action
		save.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveFile(textarea.getText());
			}
		});
		// exit file action
		exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		// clearing the text from the text field
		clear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("Clear action triggered");
			}
		});
		copy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textarea.copy();
				System.out.println("Copy action triggered");
			}
		});
		paste.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textarea.copy();
				System.out.println("Paste action triggered");
			}
		});
		changeColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// JOptionPane.showMessageDialog(null, "what kind of color do u wanna choose:
				// pink/green/blue");
				String input = JOptionPane.showInputDialog(null,
						"what kind of color do u wanna choose: pink/green/blue");
				if (input.equals("blue")) {
					textarea.setBackground(new Color(184, 203, 255));
				} else if (input.equals("pink")) {
					textarea.setBackground(new Color(246, 194, 236));
				} else if (input.equals("green")) {
					textarea.setBackground(new Color(169, 249, 214));
				}
			}
		});
		// add elements of file to file
		file.add(open);
		file.add(save);
		file.add(exit);
		// add elements of edit to edit
		edit.add(clear);
		edit.add(copy);
		edit.add(paste);
		// add elements of view to view
		view.add(changeColor);
		view.add(changeFont);
		// add elements of menu to menu/file/edit/view
		menubar.add(file);
		menubar.add(edit);
		menubar.add(view);
		// add menu to frame
		frame.setJMenuBar(menubar);
		textarea.setComponentPopupMenu(popmenu);
		JScrollPane scrollpane = new JScrollPane(textarea);
		// add scrollpane to frame
		frame.add(scrollpane, BorderLayout.CENTER);
		// set frame size and make it visible
		frame.setSize(400, 300);
		frame.setVisible(true);
	}

	// method to open a file
	public static void openFile() {
		// add ur code to open a file here...
		JOptionPane.showMessageDialog(null, "this file is opening...");
	}

	// method to save a file
	public static void saveFile(String text) {
		// add ur code to save a file here...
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
		JOptionPane.showMessageDialog(null, "THIS FILE IS BEING SAVED PLEASE WAIT...");
	}
}
