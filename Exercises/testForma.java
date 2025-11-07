package ushtrime;

public class testForma {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Forma katrori= new Katrori(5); 
		Forma drejtkendeshi = new Drejtkendeshi(3,6);
		Forma rrethi = new Rrethi(4);
		System.out.println(katrori.krijoHapesiren());
		System.out.println(drejtkendeshi.krijoHapesiren());
		System.out.println(rrethi.krijoHapesiren());

	}

}
