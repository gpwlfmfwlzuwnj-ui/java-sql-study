package Ch06_Class;

public class Car4Example {
	public static void main(String[] args) {
		Car4 car = new Car4();
		car.keyTurnOn();
		car.run();
		int speed = car.getSpeed();
		System.out.println("현재 속도는 : " + speed + " km/h입니다.");
	}
}
