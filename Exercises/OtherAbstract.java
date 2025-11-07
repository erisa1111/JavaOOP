package ushtrime;

public class OtherAbstract implements vehicle,Rentable, Purchasable{
	private String type;

    public OtherAbstract(String type) {
        this.type = type;
    }

    public void displayInfo() {
        System.out.println(type);
    }


    public void rentOut() {
        System.out.println(type + " rented out.");
    }


    public void returnVehicle() {
        System.out.println(type + " returned.");
    }

    public void sell() {
        System.out.println(type + " sold.");
    }


    public void cancelSale() {
        System.out.println("Sale of " + type + " canceled.");
    }

	@Override
	public double getPrice(int p) {
		// TODO Auto-generated method stub
		return p;
	}

}
