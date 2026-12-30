package ALL.Space;

public class Meteor implements Event{
	@Override
	public void happen(Ship ship) {
		System.out.println("운석충돌!");
		ship.changeHull(-40);
	}
}
