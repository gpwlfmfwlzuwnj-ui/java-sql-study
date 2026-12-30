package ALL.Space;

public class Ship {
	private int fuel = 100;
	private int hull = 100;
	private int score = 0;
	
	public void changeFuel(int amount) {
		fuel = Math.max(0,  Math.min(100, fuel + amount));
	}
	
	public void changeHull(int amount) {
		fuel = Math.max(0,  Math.min(100, fuel + amount));
	}
	
	public void addScore(int amount) {
		score += amount;
	}
	
	public int getFuel() {
		return fuel;
	}
	
	public int getHull() {
		return hull;
	}
	
	public int getScore() {
		return score;
	}
}
