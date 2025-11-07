
import javax.swing.*;

/** Modelon nj¨e lojtar kartash njeri */
public class HumanPlayer extends CardPlayer {
	/**
	 * Nd¨erton lojtarin
	 * 
	 * @param maxCards - numri maksimal i kartave
	 */
	public HumanPlayer(int maxCards) {
		super(maxCards);
	}

	public boolean wantsCard() {
		String response = JOptionPane.showInputDialog("D¨eshironi edhe nj¨e kart¨e (P/J)?");
		return response.equals("P") || response.equals("J");
	}
}