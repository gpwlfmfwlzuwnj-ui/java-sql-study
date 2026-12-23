package Ch06_Class.문제;

public class Volume {
	private int level = 50;
	
	private static Volume instance = new Volume();
	
	private Volume() {};
	
	public static Volume getInstance() {
		return instance;
	}
	
	int up(int amount) {
		level += amount;
		System.out.println("볼륨을 " + amount+ "만큼 올립니다.");
		return level;
	}
	void showLevel() {
		System.out.println("현재 음량 : " + level);
	}
	public static void main(String[] args) {
		Volume.getInstance().up(10);
		Volume.getInstance().up(5);
		Volume.getInstance().showLevel();
	}
}
