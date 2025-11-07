package detyre_shtepie;

import java.util.Scanner;
import java.util.*;

public class GameRunner {
	private Deck deck;
	private Player player;
	private Player dealer;

	public GameRunner(String playerName) {
		deck = new Deck();
		player = new Player(playerName);
		dealer = new Player("Dealer");
	}

	public void start() {
		deck.shuffle();
		// me sa letra deshirojme ta fillojme lojen aq here duhet ta therrasim metoden
		// addCard(),
		// ne kete rast nga dy letra per secilin
		player.addCard(deck.dealCard());
		dealer.addCard(deck.dealCard());
		player.addCard(deck.dealCard());
		dealer.addCard(deck.dealCard());

		player.printHand(false);
		System.out.println("");
		dealer.printHand(true);
		System.out.println(" ");

		while (player.getHandValue() < 21) {
			Scanner scanner = new Scanner(System.in);
			System.out.print("\nHit or stand? (H/S): ");
			String choice = scanner.nextLine().toUpperCase();
			if (choice.equals("H")) {
				player.addCard(deck.dealCard());
				System.out.println("");
				player.printHand(false);
				if (dealer.getHandValue() < 21) {
					dealer.addCard(deck.dealCard());
					System.out.println(" ");
					dealer.printHand(true);
					/*
					 * if(dealer.getHandValue() < 17) { System.out.println("nothing"); }
					 */
				} else if (dealer.getHandValue() >= 21) {
					// fituesi();
					break;
				}
			} else if (choice.equals("S")) {
				break;
			} else {
				System.out.println("Invalid choice. Try again.");
			}
		}
		// this is a comment
		/*
		 * while(dealer.getHandValue() < 21) { dealer.addCard(deck.dealCard());
		 * System.out.println(" "); dealer.printHand(true); }
		 */
		/*
		 * if(dealer.getHandValue()>21) {
		 * 
		 * }
		 */
		fituesi();

	}

	private void fituesi() {
		int playerValue = player.getHandValue();
		int dealerValue = dealer.getHandValue();

		System.out.println("\nFinal hands:");
		player.printHand(false);
		System.out.println(" ");
		dealer.printHand(false);
		System.out.println("\nThe dealer's value: ");
		dealer.printSum(dealer);

		if (playerValue > 21) {
			System.out.println("\nPlayer busts. Dealer wins!");
		} else if (playerValue == 21) {
			System.out.println("\n Woohoo! BlackJack Win for the player, You rock!");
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
		System.out.println("Welcome to BlackJack");
		System.out.println("Blackjack is a popular card game where players aim to get a "
				+ "\nhand value closer to 21 than the dealer's hand without exceeding 21.");

		System.out.print("Enter your name: ");
		String playerName = scanner.nextLine();

		GameRunner game = new GameRunner(playerName);
		game.start();

		Boolean a = true;
		while (a) {
			System.out.print("\nDo you want to play again(YES/NO): ");

			String input = scanner.next();
			if (input.toUpperCase().equals("YES")) {
				GameRunner game1 = new GameRunner(playerName);
				game1.start();
			} else if (input.toUpperCase().equals("NO")) {
				a = false;
				System.out.println("\nGame ended,thanks for playing!");
			} else {
				System.out.println("\nInvalid input, please do as follows!");

			}

		}
	}
}
