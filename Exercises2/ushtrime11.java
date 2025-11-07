package ushtrimeKoll2;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.*;

public class ushtrime11  implements MouseListener, MouseMotionListener{
	public static void main(String [] args) {
		new ushtrime11();
		
		
	}
	JLabel label = new JLabel();
	public ushtrime11() {
		JFrame frame= new JFrame();
		
		frame.setTitle("Mouse event demo");
		frame.setSize(300,200);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		label.setHorizontalAlignment(SwingConstants.CENTER);
		frame.addMouseListener(this);
		frame.addMouseMotionListener(this);
		frame.add(label);
		frame.setVisible(true);
		
		
	}


	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse was cliced at (" + e.getX()+ ","+ e.getY());
		
	}

	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse was pressed at (" + e.getX()+ ","+ e.getY()+")");
		
	}

	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse was released at (" + e.getX()+ ","+ e.getY()+")");
		
	}

	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse was exited at (" + e.getX()+ ","+ e.getY()+")");
	}



	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse is being dragged at (" + e.getX()+ ","+ e.getY()+")");
	}

	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse is being moved at (" + e.getX()+ ","+ e.getY()+")");
		
	}

}
