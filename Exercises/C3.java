package ushtrime;

public class C3 implements Convertable {
	private int x;

	public C3(int a) {
		x = a;
	}

	public double convert(int i) {
		return (double) x;
	}

}
