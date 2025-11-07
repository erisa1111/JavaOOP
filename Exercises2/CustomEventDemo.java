package ushtrimeKoll2;

public class CustomEventDemo {
	public static void main(String[] args) {
		// Krijimi i një instance të ngjarjes personale
		CustomEvent customEvent = new CustomEvent();

		// Regjistrimi i një dëgjuesi për ngjarjen personale
		CustomListener customListener = new CustomListener();
		customEvent.addCustomEventListener(customListener);

		// Shkaktimi i ngjarjes personale
		customEvent.occur();
	}
}