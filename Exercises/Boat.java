package ushtrime;

class Boat extends WaterVehicle implements Rentable {
    public Boat(String name, double price) {
        super(name, price);
    }

    @Override
    public void rentOut() {
        System.out.println(name + " rented out.");
    }

    @Override
    public void returnVehicle() {
        System.out.println(name + " returned.");
    }
}