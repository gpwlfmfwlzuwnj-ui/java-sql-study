package ALL.Space;

public class Alien implements Event, Rewardable{
	@Override
	public void happen(Ship ship) {
		System.out.println("착한 외계인을 만났다!");
		ship.changeFuel(20);
	}
	
	@Override
	public int getReward() {
		return 50;
	}
	
}
