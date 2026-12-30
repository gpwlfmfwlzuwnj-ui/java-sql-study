package ALL.Space;

public class Station implements Event{
	@Override
	public void happen(Ship ship) {
		System.out.println("정거장에서 정비!");
		ship.changeFuel(30);
		ship.changeHull(30);
	}
}
