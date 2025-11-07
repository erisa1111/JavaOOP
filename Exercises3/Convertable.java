
public interface Convertable {
	public double convert (int i);
    public default double cmimi(double a) {
    	return a;
    }
}
