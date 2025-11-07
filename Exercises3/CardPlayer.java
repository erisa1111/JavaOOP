
/** Modelon nj¨e form¨e abstrakte t¨e lojtarit me karta. */
public abstract class CardPlayer implements CardPlayerBehavior {
	private Card[] hand;
	private int count;

	/**
	 * Nd¨erton lojtarin.
	 * 
	 * @param maxCards - numri maksimal i kartave q¨e mund t’i mbaj¨e
	 */
	public CardPlayer(int maxCards) {
		hand = new Card[maxCards];
		count = 0;
	}

	
	public abstract boolean wantsCard();

	public void receiveCard(Card c) {
		hand[count] = c;
		count = count + 1;
	}

	public Card[] showCards() {
		Card[] answer = new Card[count];
		for (int i = 0; i != count; i = i + 1) {
			answer[i] = hand[i];
		}
		return answer;
	}
}