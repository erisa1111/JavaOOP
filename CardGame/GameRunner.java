package detyreShtepie1;

import java.util.Scanner;

public class GameRunner {
    private Deck deck;
    private HumanPlayer player;
    private ComputerPlayer dealer;

    public GameRunner(String playerName) {
        deck = new Deck();
        player = new HumanPlayer(2, playerName);
        dealer = new ComputerPlayer(2);
    }

    public void start() {
        deck.shuffle();

        // Deal initial cards
        player.receiveCard(deck.dealCard());
        dealer.receiveCard(deck.dealCard());
        player.receiveCard(deck.dealCard());
        dealer.receiveCard(deck.dealCard());

        player.printHand(false);
        System.out.println("");
        dealer.printHand(true);
        System.out.println(" ");

        while (player.getHandValue() < 21 && dealer.getHandValue() < 21) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("\nHit or stand? (H/S): ");
            String choice = scanner.nextLine().toUpperCase();
            if (choice.equals("H")) {
                player.receiveCard(deck.dealCard());
                System.out.println("");
                player.printHand(false);
                if (dealer.wantsCard()) {
                    dealer.receiveCard(deck.dealCard());
                    System.out.println(" ");
                    dealer.printHand(true);
                } else {
                    break;
                }
            } else if (choice.equals("S")) {
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        // Determine winner
        determineWinner();
    }

    private void determineWinner() {
        int playerValue = player.getHandValue();
        int dealerValue = dealer.getHandValue();

        System.out.println("\nFinal hands:");
        player.printHand(false);
        System.out.println(" ");
        dealer.printHand(false);
        System.out.println("\nThe dealer's value: " + dealerValue);

        if (playerValue > 21) {
            System.out.println("\nPlayer busts. Dealer wins!");
        } else if (playerValue == 21) {
            System.out.println("\nWoohoo! BlackJack Win for the player, You rock!");
        } else if (dealerValue > 21) {
            System.out.println("\nDealer busts. Player wins!");
        } else if (dealerValue == 21) {
            System.out.println("\nBlackJack for the Dealer!");
        } else if (playerValue == dealerValue) {
            System.out.println("\nIt's a tie!");
        } else if (playerValue > dealerValue) {
            System.out.println("\nPlayer wins! Keep going, one more game 'till you lose your money.");
        } else {
            System.out.println("\nDealer wins!");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to GameCard");
        System.out.println("Blackjack is a popular card game where players aim to get a "
                + "\nhand value closer to 21 than the dealer's hand without exceeding 21.");

        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        GameRunner game = new GameRunner(playerName);
        game.start();

        boolean playAgain = true;
        while (playAgain) {
            System.out.print("\nDo you want to play again (YES/NO): ");
            String input = scanner.next().toUpperCase();
            if (input.equals("YES")) {
                GameRunner newGame = new GameRunner(playerName);
                newGame.start();
            } else if (input.equals("NO")) {
                playAgain = false;
                System.out.println("\nGame ended, thanks for playing!");
            } else {
                System.out.println("\nInvalid input, please enter 'YES' or 'NO'.");
            }
        }
    }
}