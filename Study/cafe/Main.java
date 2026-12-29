package ALL.cafe;

public class Main {
	public static void main(String[] args) {
		Order order = new Order();
		
		order.addItem(new Drink("아메리카노", 4000, "ㅣ"));
		order.addItem(new Dessert("치즈케이크", 6000, 1));
		order.addItem(new Dessert("쿠키", 2500, 0));
		
		order.printReceipt();
	}
}
