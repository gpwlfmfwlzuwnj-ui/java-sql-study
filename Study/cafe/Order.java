package ALL.cafe;

public class Order {
	private MenuItem[] items = new MenuItem[10];
	private int count = 0;
	private boolean isPaid = false;
	
	public void addItem(MenuItem item) {
		items[count] = item;
		count++;
	}
	
	private int getTotal() {
		int total = 0;
		for(int i = 0; i < count; i++) {
			total += items[i].getPrice();
		}
		return total;
	}
	
	private int getDiscount() {
		int discount = 0;
		for(int i = 0; i < count; i++) {
			if(items[i] instanceof Discountable) {
				Discountable d = (Discountable) items[i];
				discount += d.getDiscountAmount();
			}
		}
		return discount;
	}
	
	public void printReceipt() {
		for(int i = 0; i < count; i++) {
			System.out.println(items[i].getName() + " " + items[i].getPrice() + "원");
		}
		System.out.println("총 금액 : " + getTotal() + "원");
		System.out.println("할인 금액 : " + getDiscount() + "원");
		System.out.println("결제 금액 : " + (getTotal() - getDiscount()) + "원");
	}
}
