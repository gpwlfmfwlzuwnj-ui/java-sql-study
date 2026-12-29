package ALL.cafe;

public class Dessert implements MenuItem, Discountable{
	private String name;
	private int price;
	private int DayOff;
	
	
	Dessert(String name, int price, int DayOff) {
		this.name = name;
		this.price = price;
		this.DayOff = DayOff;
	}
	
	public int getDiscountAmount() {
		if(DayOff >= 1) {
			return price * (20/100);
		}
		return 0;
	}
	public String getName() {
		return name;
	}
	
	public int getPrice() {
		if(DayOff >= 1) {
			return price - getDiscountAmount();
		} else {
			return price;
		}
	}
}
