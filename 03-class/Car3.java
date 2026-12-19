package Ch06_Class;

public class Car3 {
	int gas;
	
	void setGas(int gas) {
		this.gas = gas;
	}
	
	boolean isLeftGas() {
		if(gas == 0) {
			System.out.println("가스가 없습니다.");
			return false;
		}
		System.out.println("가스가 남아있습니다.");
		return true;
	}
	
	void run() {
		while(true) {
			if(gas > 0) {
				System.out.println("달립니다. (남은 가스 잔량 : " + gas);
				gas -= 1;
			}
			else {
				System.out.println("멈춥니다. (남은 가스 잔량 : " + gas);
				return;
			}
		}
	}
}
