package Ch07.Ch07_문제.Devliver_app;

public class CarDelivery extends Delivery{
	public CarDelivery(String storeName) {
		super(storeName);
	}
	@Override
	public void delivery() {
		System.out.println("[자동차] "+storeName+"의 음식을 배달합니다.");
	}
}
