package Ch08.Remote.Cafe;

public class CardPayment implements Payment, PointSaveable{
	private int price;
	@Override
	public void pay(int price) {
		System.out.println("카드로 " + price + "원 결제");
	}
	@Override
	public void savePoint(int price) {
		this.price = price / 10;
		System.out.println("카드로 계산하여 " + this.price + "포인트 적립");
	}
}
