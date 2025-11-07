package ushtrimeKoll2;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetDropEvent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class ushtrime15 {
	public static void main(String [] args) {
		JFrame frame = new JFrame();
	    frame.setLayout(new GridLayout(1,2));
	    frame.setTitle("drag and drop demo");
	    
	    DefaultTableModel model = new DefaultTableModel(5,5);
		
	    JTable sourcetable= new JTable(model);
	    JTable targettable= new JTable(model);
	    
	    sourcetable.setTransferHandler(new TransferHandler("text"));
	    targettable.setTransferHandler(new TransferHandler("text"));
	    
	    targettable.setDropTarget(new DropTarget(){
	    	public synchronized void drop (DropTargetDropEvent evt) {
	    		try {
	    			Transferable transferable = evt.getTransferable();
	    			//Transferable transferable;
					if(transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                        evt.acceptDrop(DnDConstants.ACTION_COPY);
                        String droppedText = (String) transferable.getTransferData(DataFlavor.stringFlavor);
                        // Përcakto rrjeshtin dhe kolonën ku do të shtohet teksti
                        int row = targettable.rowAtPoint(evt.getLocation());
                        int col = targettable.columnAtPoint(evt.getLocation());
                        targettable.setValueAt(droppedText, row, col);
                        evt.dropComplete(true);
                    } else {
                        evt.rejectDrop();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    evt.rejectDrop();
                }
            }
	    });
	    frame.add(new JScrollPane(sourcetable));
	    frame.add(new JScrollPane(targettable));
	    
	    frame.setSize(500,500);
	    frame.setVisible(true);
	}

}
