
public class Compute1  implements Convertable{
	private Convertable convertor;
	
	public Compute1(Convertable c) {
		convertor=c;
		
	}
	public void printConversion(int x) {
		System.out.println(convertor.convert(x));
	}
	@Override
	public double convert(int i) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	

}
