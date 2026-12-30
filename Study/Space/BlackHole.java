package ALL.Space;

public class BlackHole implements Event{
	public void happen(Ship ship) {
		System.out.println("블랙홀에 끌려간다!");
		ship.changeFuel(-50);
	}
}
