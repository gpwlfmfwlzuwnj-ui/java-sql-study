package Ch08.Remote.Cafe;

public class CafeExample {
	public static void main(String[] args) {
		Kiosk kiosk = new Kiosk();
		
		kiosk.order("아메리카노", 3000, new CardPayment());
		kiosk.order("라떼", 4000, new CashPayment());
	}
}
