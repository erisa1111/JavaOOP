package ushtrime;

abstract class WaterVehicle implements vehicle, Purchasable {
    protected String name;
    protected double price;

    public WaterVehicle(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void displayInfo() {
        System.out.println("Water Vehicle: " + name);
    }

    @Override
    public double getPrice(int p) {
        return price;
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