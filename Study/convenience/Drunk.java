package ALL.convenience;

public class Drunk implements Situation{
	public void happen(Worker worker) {
		System.out.println("취객이 들어왔다!");
		worker.getMood(-30);
	}
}
