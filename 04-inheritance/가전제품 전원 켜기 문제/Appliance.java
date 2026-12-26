package Ch07.Ch07_문제.SmartHomeExample;

public class Appliance {
	protected String name;
	public Appliance(String name) {
		this.name = name;
	}
	public void turnOn() {
		System.out.println(name+"의 전원을 켭니다.");
	}
}

