package ushtrime;

public class testSavings {

	public static void main(String[] args) {
		BankAccount test= new SavingsAccount(120);
		System.out.println(test.withdraw(10));

	}

}
