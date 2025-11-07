package ushtrime;

import javax.swing.*;

/** BankAccount manages a single bank account */
public class BankAccount implements BankAccountSpecification {
	public static int balance; // the account’s balance
// representation invariant: balance >= 0 always!

	/**
	 * Constructor BankAccount initializes the account
	 * 
	 * @param initial amount - the starting account balance, a nonnegative.
	 */
	public BankAccount(int initial_amount) {
		if (initial_amount >= 0) {
			balance = initial_amount;
		} else {
			balance = 0;
		}
	}

	/**
	 * deposit adds money to the account.
	 * 
	 * @param amount - the amount of money to be added, a nonnegative int
	 * @return true, if the deposit was successful; false, otherwise
	 */
	public boolean deposit(int amount) {
		boolean result = false;
		if (amount >= 0) {
			balance = balance + amount;
			result = true;
		} else {
			JOptionPane.showMessageDialog(null, "BankAcccount error: bad deposit amount---ignored");
		}
		return result;

	}

	// parametri formal nuk ka lidhje edhe nese eshte i ndryshem nga ai qe eshte
	// specifikuar ne metoden e interface-it
	// tipi i parametrave duhet te jete i njejte, renditja e tyre nuk ka rendesi,
	// numri i tyre duhet te jete i njejte gjithashtu
	public boolean withdraw(int amount1) {
		boolean result = false;
		if (amount1 <= balance) {
			balance = balance - amount1;
			result = true;
		}
		return result;
	}

	public int getBalance() {
		return balance;
	}

}