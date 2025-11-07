package detyreShtepie1;

abstract class CardPlayer implements CardPlayerBehavior {
    protected Card[] hand;
    private int count;

    public CardPlayer(int max_number_ofCards) {
        hand = new Card[max_number_ofCards];
    }

    public void receiveCard(Card c) {
        hand[count++] = c;
    }

    public Card[] showCards() {
        Card[] final_hand = new Card[count];
        for (int i = 0; i < count; i++) {
            final_hand[i] = hand[i];
        }
        return final_hand;
    }
}


