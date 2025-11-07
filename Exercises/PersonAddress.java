package ushtrime;

public class PersonAddress extends Person{
	private String address;
	public  PersonAddress(String the_name, String the_addr) {
		super(the_name);
		address=the_addr;
	}
	public String getAddress() {
		return address;
	}
	
	public boolean same (PersonAddress other) {
		return sameName(other) && address.equals(other.getAddress());
	}

}
