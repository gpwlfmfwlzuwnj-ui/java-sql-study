package Ch06_Class;

public class Car4 {
	int speed;
	
	int getSpeed() {
		return speed;
	}
	
	void keyTurnOn() {
		System.out.println("키를 돌려 자동차 시동을 킵니다.");
	}
	
	void run() {
		for(int i = 0; i <= 50; i+= 10) {
			speed = i;
			System.out.println("달립니다. (시속: " + speed + "km/h)");
		}
	}
}
