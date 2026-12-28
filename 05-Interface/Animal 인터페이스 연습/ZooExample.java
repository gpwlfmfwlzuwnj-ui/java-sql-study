package Ch08.Remote.Animal;

public class ZooExample {
	public static void main(String[] args) {
		Object[] ani = new Object[3];
		ani[0] = new Eagle();
		ani[1] = new Dolphin();
		ani[2] = new Duck();
		
		for(int i = 0; i < ani.length; i++) {
			if(ani[i] instanceof Flyable) {
				Flyable f = (Flyable) ani[i];
				f.fly();
			} if (ani[i] instanceof Swimmable) {
				Swimmable S = (Swimmable) ani[i];
				S.swim();
				S.rest();
			} 
		}
	}
}
