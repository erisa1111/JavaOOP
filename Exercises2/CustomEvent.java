package ushtrimeKoll2;

import java.util.ArrayList;
import java.util.List;

class CustomEvent {
	private List<CustomEventListener> listeners = new ArrayList<>();

	// Metodë për regjistrimin e dëgjuesve të ngjarjeve
	public void addCustomEventListener(CustomEventListener listener) {
		listeners.add(listener);
	}

	// Metodë për njoftimin e të gjithë dëgjuesve kur ndodh ngjarja
	public void occur() {
		System.out.println("Ngjarja personale ka ndodhur!");
		// Përcaktoni veprimet e dëgjuesve për ngjarjen
		for (CustomEventListener listener : listeners) {
			listener.handleCustomEvent();
		}
	}
}
