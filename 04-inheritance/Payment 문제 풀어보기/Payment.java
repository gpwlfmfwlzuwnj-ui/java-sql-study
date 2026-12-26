package Ch07.Ch07_문제;

public class Payment {
	protected int amount;
	
	public Payment(int amount) {
		this.amount = amount;
	}
	public void pay() {
		System.out.println(amount + "원을 기본 결제합니다.");
	}
}
