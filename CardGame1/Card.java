package detyre_shtepie;

enum Suit {
    CLUBS,
    DIAMONDS,
    HEARTS,
    SPADES
}

// Enum for card values
enum Value {
    ACE,
    TWO,
    THREE,
    FOUR,
    FIVE,
    SIX,
    SEVEN,
    EIGHT,
    NINE,
    TEN,
    JACK,
    QUEEN,
    KING
}

public class Card {
	private Suit suit;
	private String rank;
	private Value value;

	public Card(Suit suit, String rank, Value value) {
		this.suit = suit;
		this.rank = rank;
		this.value = value;
	}

	 public Suit getSuit() {
	        return suit;
	    }

	    public Value getValue() {
	        return value;
	    }
	

	public String toString() {
		return rank + " of " + suit;
	}

}
