package Ch08.Remote.Cafe;

public class Kiosk {
	public void order(String menu, int price, Payment payment) {
		System.out.println("주문 : " + menu);
		payment.pay(price);
		if ( payment instanceof PointSaveable) {
			PointSaveable pay = (PointSaveable) payment;
			pay.savePoint(price);
		}
	}
}
