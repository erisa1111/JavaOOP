package ushtrime;

abstract class GroundVehicle implements vehicle, Rentable, Purchasable {
    protected String name;
    protected double price;

    public GroundVehicle(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void displayInfo() {
        System.out.println("Ground Vehicle: " + name);
    }

    @Override
    public double getPrice(int p) {
        return price;
    }

    @Override
    public void rentOut() {
        System.out.println(name + " rented out.");
    }

    @Override
    public void returnVehicle() {
        System.out.println(name + " returned.");
    }

    @Override
    public void sell() {
        System.out.println(name + " sold.");
    }

    @Override
    public void cancelSale() {
        System.out.println("Sale of " + name + " canceled.");
    }
}

