package ALL.cafe;

public class Drink implements MenuItem{
	private String name;
	private int price;
	private String size;
	
	Drink(String name, int price, String size) {
		this.name = name;
		this.price = price;
		this.size = size;
	}
	@Override
	public String getName() {
		if(size == "L") {
			return name+"(L)";
		} else {
			return name;
		}
	}
	@Override
	 public int getPrice() {
		if(size == "L") {
			price += 500; 
			return price;
		} else {
			return price;
		}
	}
}
