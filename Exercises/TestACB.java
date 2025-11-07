package ushtrime;

public class TestACB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		I x= new C();
		x.f(21);
		((C)x).g();
		C y=(C) x;
		y.g();
		if (x instanceof C) {
			 ((C)x).g();
		}

	}

}
