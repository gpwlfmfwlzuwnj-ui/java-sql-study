package Ch06_Class;

public class Battery {
	int level = 100;
	
	boolean use(int amount) {
		if((level - amount) >= 0) {
			level = level - amount;
			System.out.println("배터리를 소모했습니다. 현재 잔량 : " + level);
			return true;
		} else {
			System.out.println("배터리가 부족합니다.");
			return false;
		}
	} 
	
	int charge(int amount) {
		if((level) >= 100) {
			System.out.println("현재 배터리가 풀 충전되어 더 이상 충전할 수 없습니다.");
			return level;
		} else if((level + amount) >= 100){
			int left_gas = 100 - level;
			System.out.println(left_gas+" 만큼 배터리를 충전 완료하였고 더 이상 충전할 수 없습니다.");
			level = 100;
			return level;
		} else {
			level = level + amount;
			System.out.println("현재 배터리가 충전되어 남은 량은 : " + level + "입니다.");
			return level;
		}
	}
}
