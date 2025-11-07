package ushtrime;

public class Drejtkendeshi extends Forma {
	private double aa;
	private double bb;

	public Drejtkendeshi(double a, double b) {
		aa = a;
		bb = b;
	}

	public double krijoHapesiren() {
		return aa * bb;
	}

}
