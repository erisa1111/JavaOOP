package ushtrime;

public class ushtrime1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	private Convertable convertor;
	 public ushtrime1(Convertable c)
	 { convertor = c; }
	 public void printConversion(int x)
	 { System.out.println(convertor.convert(x)); }
	/*Convertable c;
	public ushtrime1()
	{ c = new Convertable();// smunesh me kriju objekt nga interfejsi }
	public void printIt(int v)
	{ System.out.println(c.convert(v)); }*/

}
