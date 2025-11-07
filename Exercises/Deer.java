package ushtrime;

public class Deer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	public static void sound() {
		System.out.println("whoooshee");
	}
	public static void eat() {
		System.out.println("Deer eats grass");
	}
	public static void sleep(String time) {
		System.out.println("Deer sleeps a lot");
		if (time.equals("Morning")) {
			System.out.println("deer is up in the morning");
		}
		else {System.out.println("deer is asleep during night");}
	}
	

}
