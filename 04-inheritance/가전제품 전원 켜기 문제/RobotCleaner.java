package Ch07.Ch07_문제.SmartHomeExample;

public class RobotCleaner extends Appliance{
	public RobotCleaner(String name) {
		super(name);
	}
	@Override
	public void turnOn() {
		System.out.println("[로봇청소기] "+ name + "이(가) 청소를 시작합니다.");
	}
}
