package ushtrime;

public class Compute3 {
	Convertable c;

	public Compute3(Convertable c) {
		this.c = c;
	}

	public void printIt(int v) {
		System.out.println(c.convert(v));
	}

}
