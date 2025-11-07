package ushtrimeKoll2;

/** Modelon numeruesin. */
public class Counter {
	private int count;

	/**
	 * Inicializon numeruesin.
	 * 
	 * @param start - vlera fillestare e numeruesit
	 */
	public Counter(int start) {
		count = start;
	}

	/** Azhuron numeruesin. */
	public void increment() {
		count = count + 1;
	}

	/**
	 * I qaset numeruesit.
	 * 
	 * @return vlera e numeruesit count
	 */
	public int countOf() {
		return count;
	}
}