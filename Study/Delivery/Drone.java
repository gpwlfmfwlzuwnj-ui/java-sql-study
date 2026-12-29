package ALL.Delivery;

public class Drone implements Delivery{
	@Override
	public int delivery(int distance) {
		System.out.println("드론 : 하늘로 슝!");
		return distance * 2;
	}
}
