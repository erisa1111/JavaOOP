package ushtrime;

public class testVehicles {

	    public static void main(String[] args) {
	        // Create instances of Ship, Boat, Airplane, and Helicopter
	        Ship ship = new Ship("Cargo Ship", 1000000.0);
	        Boat boat = new Boat("Speed Boat", 50000.0);
	        Airplane airplane = new Airplane("Boeing 747", 50000000.0);
	        Helicopter helicopter = new Helicopter("Black Hawk", 15000000.0);

	        // Test displayInfo and getPrice methods
	        ship.displayInfo();
	        System.out.println("Price: $" + ship.getPrice(10000));

	        boat.displayInfo();
	        System.out.println("Price: $" + boat.getPrice(2000));

	        airplane.displayInfo();
	        System.out.println("Price: $" + airplane.getPrice(150000));

	        helicopter.displayInfo();
	        System.out.println("Price: $" + helicopter.getPrice(30000));

	        // Test rentOut and returnVehicle methods for boat
	        boat.rentOut();
	        boat.returnVehicle();

	        // Test sell and cancelSale methods for other vehicles
	        airplane.sell();
	        helicopter.cancelSale();
	    }
	}


