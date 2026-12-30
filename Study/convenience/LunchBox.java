package ALL.convenience;

public class LunchBox implements Situation{
	public void happen(Worker worker) {
		worker.getEnergy(30);
		worker.getMood(10);
		System.out.println("도시락을 먹었다!");
	}
}
