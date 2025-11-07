
/** Definon sjelljen e pritur nga lojtari me karta. */
public interface CardPlayerBehavior {
	/** Kthen se a d¨eshiron lojtari edhe nj¨e kart¨e t¨e re. */
	public boolean wantsCard();

	/**
	 * Pranon nj¨e kart¨e.
	 * 
	 * @param c - karta q¨e pranohet
	 */
	public void receiveCard(Card c);

	/**
	 * Afishon dor¨en e lojtarit.
	 * 
	 * @return nj¨e varg i cili p¨ermban kartat e dor¨es
	 */
	public Card[] showCards();
}