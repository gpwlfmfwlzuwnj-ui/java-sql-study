package ALL.Delivery;

public class Bike implements Delivery{
	@Override
	public int delivery(int distance) {
		System.out.println("오토바이: 부릉부릉!");
		return 3*distance;
	}
}
