package Ch07.Ch07_문제;

public class CardPayment extends Payment{
	
	public CardPayment(int amount) {
		super(amount);
	}
	
	@Override
	public void pay() {
		System.out.println("[카드]"+amount+"원이 결제되었습니다.");
	}
	
	public void checkPoint() {
		System.out.println("카드 포인트가 적립됩니다.");
	}
}
