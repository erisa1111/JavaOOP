package detyreShtepie1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

class Deck {
    private List<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        String[] suits = {"Clubs", "Hearts", "Diamonds", "Spades"};
        String[] ranks = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};

        // Create cards for each suit and rank
        for (String suit : suits) {
            for (int i = 0; i < ranks.length; i++) {
                int value = i + 1;
                if (value > 10) {
                    value = 10; // Face cards have value 10
                }
                cards.add(new Card(suit, ranks[i], value));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card dealCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    public int getSize() {
        return cards.size();
    }
}
