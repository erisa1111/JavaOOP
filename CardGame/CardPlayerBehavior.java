package detyreShtepie1;

public interface CardPlayerBehavior {
    boolean wantsCard();
    void receiveCard(Card c);
    Card[] showCards();
}