package Ch06_Class;

public class BankAccountExample {
	public static void main(String[] args) {
		BankAccount Bank = new BankAccount();
		
		Bank.deposit(30);
		Bank.withdraw(20);
		Bank.withdraw(30);
	}
}
