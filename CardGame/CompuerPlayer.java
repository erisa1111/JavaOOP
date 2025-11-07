package detyreShtepie1;

import javax.swing.*;
class ComputerPlayer extends CardPlayer {
    public ComputerPlayer(int max_number_ofCards) {
        super(max_number_ofCards);
    }

    public boolean wantsCard() {
        for (Card card : hand) {
            if (card != null && (card.getSuit().equals("Clubs") || card.getValue() == 1)) {
                return false; // Game ends if an ACE or a Club is found.
            }
        }
        return true;
    }

    public void printHand(boolean hideFirstCard) {
        System.out.println("Dealer's Hand:");
        for (int i = 0; i < hand.length; i++) {
            if (i == 0 && hideFirstCard) {
                System.out.println("Hidden Card");
            } else {
                System.out.println(hand[i]);
            }
        }
    }

    public int getHandValue() {
        int totalValue = 0;
        boolean hasAce = false;
        for (Card card : hand) {
            if (card != null) {
                totalValue += card.getValue();
                if (card.getValue() == 1) {
                    hasAce = true;
                }
            }
        }
        if (hasAce && totalValue <= 11) {
            totalValue += 10; // Counting Ace as 11
        }
        return totalValue;
    }
}
