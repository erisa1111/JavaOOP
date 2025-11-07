package ushtrime;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.awt.dnd.*;
import java.awt.datatransfer.*;

public class Dritarja {

	public static void main(String[] args) {
        JFrame frame = new JFrame("Window Events Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Adding WindowListener
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                System.out.println("Window activated");
            }

            @Override
            public void windowOpened(WindowEvent e) {
                System.out.println("Window opened");
            }

            @Override
            public void windowDeiconified(WindowEvent e) {
                System.out.println("Window restored from minimized");
            }

            @Override
            public void windowIconified(WindowEvent e) {
                System.out.println("Window minimized");
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
                System.out.println("Window deactivated");
            }

            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println("Window shut down");
            }
        });

        // Adding DropTarget
        DropTarget dropTarget = new DropTarget(frame, new DropTargetListener() {
            @Override
            public void dragEnter(DropTargetDragEvent dtde) {
                // Accept drag enter event
                dtde.acceptDrag(DnDConstants.ACTION_COPY);
            }

            @Override
            public void dragOver(DropTargetDragEvent dtde) {
                // Accept drag over event
            }

            @Override
            public void dropActionChanged(DropTargetDragEvent dtde) {
                // Accept drop action changed event
            }

            @Override
            public void dragExit(DropTargetEvent dte) {
                // Accept drag exit event
            }

            @Override
            public void drop(DropTargetDropEvent dtde) {
                // Accept drop event
                try {
                    Transferable transferable = dtde.getTransferable();
                    if (transferable.isDataFlavorSupported(DataFlavor.javaFileListFlavor)) {
                        dtde.acceptDrop(DnDConstants.ACTION_COPY);
                        java.util.List<File> files = (java.util.List<File>) transferable.getTransferData(DataFlavor.javaFileListFlavor);
                        if (files.size() == 1) {
                            File file = files.get(0);
                            if (file.getName().toLowerCase().endsWith(".jpg") || file.getName().toLowerCase().endsWith(".png")) {
                                // Load and display the dropped image
                                ImageIcon imageIcon = new ImageIcon(file.getAbsolutePath());
                                JLabel label = new JLabel(imageIcon);
                                frame.getContentPane().removeAll();
                                frame.getContentPane().add(label);
                                frame.revalidate();
                                frame.repaint();
                            }
                        }
                        dtde.dropComplete(true);
                    } else {
                        dtde.rejectDrop();
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    dtde.rejectDrop();
                }
            }
        });

        frame.setVisible(true);
    }
}