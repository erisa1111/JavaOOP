package ushtrime;

public class Cat extends Animal{
	private String type;
	public Cat(String the_name,String the_type) {
		super(the_name);
		type=the_type;
		
	}
	public String getType() {
		return type;
	}
	public boolean same(Cat other) {
		return sameName(other)&& type.equals(other.getType());
	}
    
}
