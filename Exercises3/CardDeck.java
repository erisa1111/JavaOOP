
public class CardDeck {
	private Card[] deck = new Card[4 * Card.SUIT_SIZE];
	private int count;

	/** Krijon shpil t¨e ri me t¨e gjitha kartat. */
	public CardDeck() {
		createSuit(Card.SPADES);
		createSuit(Card.HEARTS);
		createSuit(Card.DIAMONDS);
		createSuit(Card.CLUBS);
	}

	/**
	 * Merr nj¨e kart¨e t¨e re nga shpili.
	 * 
	 * @return nj¨e kart¨e t¨e re (ose null n¨ese nuk ka karta)
	 */
	public Card newCard() {
		Card nextCard = null;
		if (count == 0) {
			System.out.println("Gabim: nuk kan¨e mbetur karta");
		} else {
			int index = (int) (Math.random() * count);
			nextCard = deck[index];
			for (int i = index + 1; i != count; i = i + 1)
// kartat nga index+1...i-1 jan¨e l¨evizur n¨e t¨e majt¨e
			{
				deck[i - 1] = deck[i];
			}
			count = count - 1;
		}
		return nextCard;
	}

	/**
	 * Tregon se a ka akoma karta n¨e shpil.
	 * 
	 * @return se a ¨esht¨e shpili jo i zbraz¨et
	 */
	public boolean moreCards() {
		return count > 0;
	}

	private void createSuit(String s) {
		for (int i = 1; i <= Card.SUIT_SIZE; i = i + 1) {
			deck[count] = new Card(s, i);
		}
		count = count + 1;
	}
}
