package ushtrime;

public abstract class punonjes {
	String Emri;
	String Mbiemri;
	int Oret;
	int WageperHr;
	String Pozita;
	static int daysOff;
	
	public abstract void llogaritPagen (int Wage,String name);
	public abstract void shfaqInfo(String name, String surname, String Pozita );
	public static void ditetPushim(int SpentDays, String emri) {
		daysOff=20;
		System.out.println("Available daysoff for "+emri+" are:"+ (daysOff-SpentDays));
		
		
	}

}
