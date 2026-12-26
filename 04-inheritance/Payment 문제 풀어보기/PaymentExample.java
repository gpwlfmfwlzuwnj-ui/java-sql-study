package Ch07.Ch07_문제;

public class PaymentExample {
	public static void main(String[] args) {
		Payment[] payments = new Payment[3];
		payments[0] = new CashPayment(1000);
		payments[1] = new KakaoPayment(5500);
		payments[2] = new CardPayment(3000);
		
		for(int i = 0; i < payments.length; i++) {
			payments[i].pay();
			if(payments[i] instanceof CardPayment) {
				CardPayment card = (CardPayment) payments[i];
				card.checkPoint();
			}
		}
	}
}
