package Ch07.Ch07_문제;

public class KakaoPayment extends Payment{
	
	public KakaoPayment(int amount) {
		super(amount);
	}
	@Override
	public void pay() {
		System.out.println("[카카오페이]"+amount+"원이 간편 결제되었습니다.");
	}
}
