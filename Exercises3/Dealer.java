//pytje 3. Shkruani class Dealer sipas specifikimit t¨e dh¨en¨e n¨e tabel¨en:
/** Modelon nj¨e shp¨erndar¨es kartash. */
public class Dealer {
	private CardDeck deck;

	/** Konstrukton shp¨erndar¨esin. */
	public Dealer() {
		deck = new CardDeck();
	}

	/**
	 * I jep lojtarit t¨e dh¨en¨e nj¨e num¨er t¨e dh¨en¨e kartash, nj¨e nga nj¨e.
	 * 
	 * @param p        - lojtari q¨e pranon kartat
	 * @param numCards - numri i kartave t¨e ndara
	 */
	public void dealTo(CardPlayerBehavior p, int numCards) {
		boolean processing = true;
		int i = 0;
		while (i < numCards && deck.moreCards()) {
			p.receiveCard(deck.newCard());
			i++;
		}
	}
}
