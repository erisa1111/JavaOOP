package ushtrime;

public class Programeri extends punonjes{
	
	
	public void llogaritPagen(int Wage, String name) {
		int Paga=Wage*8*20;
		System.out.println("Paga per puntorin "+name+" eshte: "+Paga+"$ per muaj");
	}


	@Override
	public void shfaqInfo(String name, String surname, String pozita) {
		// TODO Auto-generated method stub
		System.out.println("Info per puntorin: "+name+" "+ surname+ " ka poziten "+pozita);
		
	}
	

}
