package Ch07.Ch07_문제.Devliver_app;

public class DroneDelivery extends Delivery{
	public DroneDelivery(String storeName) {
		super(storeName);
	}
	@Override
	public void delivery() {
		System.out.println("[드론] " + storeName + "의 음식을 배달합니다.");
	}
	
	public void checkBattery() {
		System.out.println(storeName + " 드론의 배터리를 확인합니다.");
	}
}
