package ALL.convenience;

public class Truck implements Situation{
	public void happen(Worker worker) {
		System.out.println("물건이 도착했다!");
		worker.getEnergy(-20);
	}
}
