package ALL.Delivery;

public class Main {
	public static void main(String[] args) {
		Delivery[] del = new Delivery[3];
		del[0] = new Bike();
		del[1] = new Drone();
		del[2] = new Turtle();
		
		for(int i = 0; i < del.length; i++) {
			int time = del[i].delivery(5);
			System.out.println("걸린 시간 : " + time + "분");
			if(time > 30) {
				System.out.println("치킨이 식었어요 😢");
			} else {
				System.out.println("따끈따끈해요 🍗");
			}
		}
	}
}
