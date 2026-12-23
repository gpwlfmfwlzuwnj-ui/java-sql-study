package Ch06_Class.문제;

public class GameScore {
	static int score = 0;
	
	private static GameScore instance = new GameScore();
	
	private GameScore() {};
	
	public static GameScore getInstance() {
		return instance;
	}
	
	void addScore(int point) {
		score += point;
	}
	
	int getScore() {
		System.out.println("현재 점수는 : " + score + " 입니다.");
		return score;
	}
	
	public static void main(String[] args) {
		GameScore.getInstance().addScore(10);
		GameScore.getInstance().addScore(20);
		GameScore.getInstance().getScore();
	}
}


