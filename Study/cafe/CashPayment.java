package ALL.cafe;

public class CashPayment implements Payment{
	private int money;
	public CashPayment(int money) {
		this.money = money;
	}
	
	@Override
	public void pay(int amount) {
		System.out.println("현금 결제 성공 " + (money - amount));
	}
}
