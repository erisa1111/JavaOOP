package ushtrimeKoll2;

import java.util.Timer;
import java.util.TimerTask;

public class TimerEventHandlerDemo {
	 public static void main(String[] args) {
	        Timer timer = new Timer();
	        
	        // Përcaktoni një detyrë për të kryer në intervalin e dhënë
	        TimerTask task = new TimerTask() {
	            int counter = 0;

	            public void run() {
	                // Kryeni veprimet që dëshironi të realizohen në secilin interval
	                System.out.println("Ngjarja e kohëmatësit - Përditësimi " + counter++);
	            }
	        };

	        // Vendosni kohën fillestare për detyrën dhe intervalin midis secilës detyre
	        long delay = 0; // Filloni menjëherë
	        long period = 2000; // Përditëso në intervalin e çdo 2 sekondave
	        
	        // Planifikoni ekzekutimin e detyrës në intervale të rregullta
	        timer.scheduleAtFixedRate(task, delay, period);
	    }

}
