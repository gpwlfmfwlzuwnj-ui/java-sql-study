package ALL.Space;

public class Main {
	public static void main(String[] args) {
		Station station = new Station();
		Event[] events = {
		    station, new Meteor(), new Alien(), station,
		    new BlackHole(), new Meteor(), new Meteor(), new Alien()
		};
		Ship ship = new Ship();
		
		for(int i = 0; i < events.length; i++) {
			ship.changeFuel(-10);
			events[i].happen(ship);
			if(events[i] instanceof Rewardable) {
				Rewardable r = (Rewardable) events[i];
				ship.addScore(r.getReward());
			}
			System.out.println("연로: " + ship.getFuel() + " / 선체: " + ship.getHull());
			
			if(ship.getFuel() == 0 || ship.getHull() == 0) {
				break;
			}
		}
		if(ship.getFuel() > 0 && ship.getHull() > 0) {
			System.out.println("화성 도착!");
		} else {
			System.out.println("화성 도착 실패...");
		}
	}
}
