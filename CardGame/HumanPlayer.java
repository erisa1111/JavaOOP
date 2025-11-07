package detyreShtepie1;

import java.util.Scanner;

import javax.swing.JOptionPane;

class HumanPlayer extends CardPlayer {
    private String name;

    public HumanPlayer(int max_number_ofCards, String name) {
        super(max_number_ofCards);
        this.name = name;
    }

    public boolean wantsCard() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Do you want another card? (Y/N): ");
        String response = scanner.nextLine();
        return response.equalsIgnoreCase("Y");
    }

    public void printHand(boolean hideFirstCard) {
        System.out.println(name + "'s hand:");
        for (int i = 0; i < hand.length; i++) {
            if (i == 0 && hideFirstCard) {
                System.out.println("Hidden");
            } else {
                System.out.println(hand[i]);
            }
        }
        if (!name.equals("Dealer")) {
            System.out.println("\nThe player's value:");
            System.out.println(getHandValue());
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