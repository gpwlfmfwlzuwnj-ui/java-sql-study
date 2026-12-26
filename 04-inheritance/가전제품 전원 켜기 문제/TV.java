package Ch07.Ch07_문제.SmartHomeExample;

public class TV extends Appliance{
	public TV(String name) {
		super(name);
	}
	
	@Override
	public void turnOn() {
		System.out.println("[TV] "+ name + " 화면이 켜집니다.");
	}
	
	public void changeChannel(int ch) {
		System.out.println(ch+"번 채널로 이동합니다.");
	}
}
