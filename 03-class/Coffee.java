package Ch06_Class.문제;

public class Coffee {
	private String menu;
	private int price;
	private static int totalOrders = 0;
	
	public Coffee() {
		menu = "아메리카노";
		price = 4500;
		totalOrders += 1;
	}
	
	public Coffee(String menu, int price) {
		this.menu = menu;
		this.price = price;
		totalOrders += 1;
	}
	
	public int getPrice() {
		System.out.println("현재 "+ menu+"의 값은 " + price + "입니다.");
		return price;
	}
	
	public void setPrice(int price) {
		if(price <= 0) {
			System.out.println("현재 입력된 값이 0 혹은 음수임으로 값을 0으로 설정합니다.");
			this.price = 0;
		} else {
			System.out.println(menu + "의 값을 " + price + "로 설정합니다.");
			this.price = price;
		}
	}
	public void sizeUp() {
		int price1 = this.price;
		this.price += 500;
		System.out.println("사이즈를 업하여 500원을 더합니다. " + price1 + " -> " + this.price);
	}
	
	public void sizeUp(int extra) {
		System.out.println("현재 값에 "+ extra +" 만큼 더합니다.");
		this.price += extra;
	}
	
	public void showInfo() {
		System.out.println("메뉴 : " + menu + " | 가격 : " + price);
	}
	
	public static void showTotalOrder() {
		System.out.println("총 주문 수 : " + totalOrders +  "잔 입니다.");
	}
	
	public static void main(String[] args) {
		Coffee c1 = new Coffee();
		c1.sizeUp();
		c1.showInfo();
		
		Coffee c2 = new Coffee("카페라떼", 5000);
		c2.sizeUp(1000);
		c2.showInfo();
		c2.setPrice(-1000);
		c2.getPrice();
		Coffee.showTotalOrder();
	}
 }
