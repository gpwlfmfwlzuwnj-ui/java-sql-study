package Ch06_Class;

public class Elevator {
	int floor = 1;
	boolean doorOpen = false;
	
	void openDoor() {
		System.out.println("문이 열렸습니다.");
		doorOpen = true;
	}
	void closeDoor() {
		System.out.println("문이 닫혔습니다.");
		doorOpen = false;
	}
	

	boolean canMove() {
		if (doorOpen) {
			System.out.println("문이 열려있습니다. 문을 닫아주세요.");
			return false;
		}
		return true;
	}
	
	int moveUp(int targetFloor) {
		if (!canMove()) {
			return floor;
		}
		if (targetFloor <= 10 && targetFloor > 1) {
			floor = targetFloor;
			System.out.println("선택하신 층은 : " + floor + " 입니다.");
			System.out.println("선택하신 층으로 이동하였습니다 -> " + floor + "층입니다.");
			return floor;
		} else if(floor == targetFloor) {
			System.out.println("선택하신 층은 이미 해당 층입니다. : " + floor + "층");
			return floor;
			} else {
				System.out.println("현재 선택하신 층은 이동할 수 없습니다.");
				return floor;
			}
		}
	}


