package Ch06_Class;

public class ElevatorExample {
	public static void main(String[] args) {
		Elevator el = new Elevator();
		
		el.openDoor();
		el.moveUp(3);
		el.closeDoor();
		el.moveUp(2);
		el.moveUp(10);
		
		el.moveUp(11);
	}
}
