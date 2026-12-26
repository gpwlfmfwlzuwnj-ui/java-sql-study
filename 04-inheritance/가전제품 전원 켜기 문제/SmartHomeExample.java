package Ch07.Ch07_문제.SmartHomeExample;

public class SmartHomeExample {
	public static void main(String[] args) {
		Appliance[] devices = new Appliance[3];
		devices[0] = new AirConditioner("삼성 무풍");
		devices[1] = new TV("LG 올레드");
		devices[2] = new RobotCleaner("로보락");
		
		for(int i = 0; i < devices.length; i++) {
			devices[i].turnOn();
			if(devices[i] instanceof AirConditioner) {
				AirConditioner air = (AirConditioner) devices[i];
				air.setTemp(24);
			} else if (devices[i] instanceof TV) {
				TV tv = (TV) devices[i];
				tv.changeChannel(7);
			}
		}
	}
}
