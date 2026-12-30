package ALL.convenience;

public class Regular implements Situation, Sellable{
	public void happen(Worker worker) {
		System.out.println("단골손님이 왔다!");
		worker.getMood(20);
	}
	
	public int getSales() {
		return 5000;
	}
}
