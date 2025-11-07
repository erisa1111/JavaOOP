package detyre_shtepie;


import java.util.ArrayList;
import java.util.List;

public class Player {
	private String name;
	private List<Card> hand;

	public Player(String name) {
		this.name = name;
		hand = new ArrayList<>();
	}

	public void addCard(Card card) {
		hand.add(card);
	}
	// this ia a comment
	/*
	 * public int getHandValueDealer() { int value = 0; for(int i =1; i<hand.size();
	 * i++) { value += ; } return value; }
	 */

	public int getHandValue() {
		int value = 0;
		for (Card card : hand) {
			value += card.getValue();
		}
		return value;
	}

	public void printHand(boolean hideFirstCard) {
		System.out.println(name + "'s hand:");
		for (int i = 0; i < hand.size(); i++) {
			if (i == 0 && hideFirstCard) {
				System.out.println("Hidden");
			} else {
				System.out.println(hand.get(i));
			}
		}
		if (this.name == "Dealer") {
		} else {
			System.out.println("\nthe players value:");
			System.out.println(getHandValue());
		}

	}

	public void printSum(Player a) {
		System.out.println(a.getHandValue());
	}
}
