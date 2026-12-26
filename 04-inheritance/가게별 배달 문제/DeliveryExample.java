package Ch07.Ch07_문제.Devliver_app;

public class DeliveryExample {
	public static void main(String[] args) {
		Delivery[] del = new Delivery[3];
		del[0] = new BikeDelivery("치킨집");
		del[1] = new CarDelivery("피자집");
		del[2] = new DroneDelivery("카페");
		
		System.out.println("=== 배달 시작 ===");
		for(int i = 0; i < del.length; i++) {
			del[i].delivery();
			if(del[i] instanceof BikeDelivery) {
				BikeDelivery bike = (BikeDelivery) del[i];
				bike.takeShortcut();
			} else if(del[i] instanceof DroneDelivery) {
				DroneDelivery drone = (DroneDelivery) del[i];
				drone.checkBattery();
			}
		}
	}
}
