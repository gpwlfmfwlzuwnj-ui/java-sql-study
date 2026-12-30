package ALL.convenience;

public class Worker {
	private int energy = 100;
	private int mood = 50;
	private int sales = 0;
	
	public void getEnergy(int energy) {
		this.energy += energy;
		this.energy = Math.max(0, Math.min(100, this.energy));
	}
	
	public void getMood(int mood) {
		this.mood += mood;
		this.mood = Math.max(0, Math.min(100, this.mood));
	}

	
	public void Sales(int sales) {
		this.sales += sales;
	}
	
	public int next() {
		energy -= 10;
		return energy;
	}
	
	public int showSales() {
		return sales;
	}
	
	public int showEnergy() {
	
		return energy;
	}
	
	public int showMood() {
		return mood;
	}
}
