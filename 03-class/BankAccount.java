package Ch06_Class;

public class BankAccount {
	int balance = 0;
	
	int deposit(int amount) {
		balance = balance + amount;
		System.out.println("입금하여 총 금액은 : " + balance + "입니다.");
		return balance;
	}
	
	boolean withdraw(int amount) {
		if((balance - amount) >= 0) {
			balance = balance - amount;
			System.out.println("출금이 진행되어 총 금액은 : " + balance + "입니다.");
			return true;
		} else {
			System.out.println("잔액이 부족하여 출금을 진행할 수 없습니다.");
			return false;
		}
	}
}
