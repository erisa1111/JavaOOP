package ushtrime;

public interface BankAccountSpecification {
	/**
	 * deposit adds money to the account
	 * 
	 * @param amount - the amount of the deposit, a nonnegative integer
	 */
	public boolean deposit(int amount);

	/**
	 * withdraw deducts money from the account, if possible
	 * 
	 * @param amount - the amount of the withdrawal, a nonnegative integer
	 * @return true, if the the withdrawal was successful; return false, otherwise.
	 */
	public boolean withdraw(int amount);

	public int getBalance();
}