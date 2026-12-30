package ALL.convenience;

public class Rush implements Situation, Sellable{
	public void happen(Worker worker) {
		System.out.println("손님이 몰려온다!");
		worker.getEnergy(-20);
	}
	
	public int getSales() {
		return 30000;
	}
}
