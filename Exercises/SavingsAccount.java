package ushtrime;

public class SavingsAccount  extends BankAccount{
	public SavingsAccount(int initial_amount) {
		super(initial_amount);
		
	}
	double amount;
	double balance=BankAccount.balance;
	//BankAccountSpecification b= new BankAccount(150);
	
	//BankAccount bank = BankAccount(150);
	/*public SavingsAccount(double a) {
		amount=a;
	}*/
	public boolean withdraw(int amount) {
		boolean result=false;
		if((balance-amount)>=100) {
			if (amount >= 0) {
				balance = balance + amount;
				result = true;
			}
		}
		else {
			result=false;
		}
		//System.out.println(amount);
		return result;
		
	}

}
