package ALL.cafe;

public class CardPayment implements Payment{
	private int limit = 10000;
	public CardPayment(int limit) {
		this.limit = limit;
	}
	@Override
	public void pay(int amount) {
		if(limit < amount) {
			System.out.println("카드 결제 실패: 한도 초과");
		} else {
			System.out.println("카드 결제 성공");
		}
	}
}
