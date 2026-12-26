package Ch07.Ch07_문제;

public class CashPayment extends Payment{
	public CashPayment(int amount) {
		super(amount);
	}
	@Override
	public void pay() {
		System.out.println("[현금]"+amount+"원이 간편 결제되었습니다.");
	}
}
