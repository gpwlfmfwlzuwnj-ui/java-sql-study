package Ch08.Remote.Cafe;

public class CashPayment implements Payment{
	@Override
	public void pay(int price) {
		System.out.println("현금으로 " + price + "원 결제");
	}
}
