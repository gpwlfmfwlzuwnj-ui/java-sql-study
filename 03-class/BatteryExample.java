package Ch06_Class;

public class BatteryExample {
	public static void main(String[] args) {
		Battery bt = new Battery();
		
		bt.use(20);
		bt.charge(30);
		bt.use(50);
		bt.charge(20);
	}
}
