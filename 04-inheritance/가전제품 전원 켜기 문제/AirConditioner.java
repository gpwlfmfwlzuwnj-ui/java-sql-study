package Ch07.Ch07_문제.SmartHomeExample;

public class AirConditioner extends Appliance{
	public AirConditioner(String name) {
		super(name);
	}
	@Override
	public void turnOn() {
		System.out.println("[에어컨] "+name+"이(가) 시원한 바람을 냅니다.");
	}
	public void setTemp(int temp) {
		System.out.println("희망 온도를 " + temp+ "도로 설정합니다.");
	}
}
