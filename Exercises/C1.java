package ushtrime;

public class C1 implements Convertable {
	private int x;
	public C1(int a) { x = a; }
	public double convert(int j)
	{ return x + j; }

}
