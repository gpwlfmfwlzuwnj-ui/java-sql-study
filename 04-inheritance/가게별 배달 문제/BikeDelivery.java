package Ch07.Ch07_문제.Devliver_app;

public class BikeDelivery extends Delivery{
	public BikeDelivery(String storeName) {
		super(storeName);
	}
	@Override
	public void delivery() {
		System.out.println("[오토바이] "+storeName+"의 음식을 배달합니다.");
	}
	public void takeShortcut() {
		System.out.println(storeName+" 오토바이가 지름길로 갑니다.");
	}
}
