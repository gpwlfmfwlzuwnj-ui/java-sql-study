package ALL.Delivery;

public class Turtle implements Delivery{
	@Override
	public int delivery(int distance) {
		System.out.println("거북이 : 느릿느릿...");
		return 30 * distance;
	}
}
