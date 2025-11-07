package ushtrime;

public class Animal {
	private String name;
	public Animal(String n) {
		name=n;
	}
	public String getName() {
		return name;
	}
	public boolean sameName(Animal other) {
		return getName().equals(other.getName());
	}

}
