package ushtrime;

public class TestAnimal1 {

	public static void main(String[] args) {
		Tiger tiger= new Tiger();
		Animal1 lion= new Lion();
		tiger.sound();
		lion.sound();
		Deer.sound();
		tiger.sleep();
		lion.sleep();
		Deer.sleep("Afternoon");
		tiger.eat("Carrot");
		lion.eat();
		Deer.eat();

	}

}
