package Ch05;

public class AdvancedForExample {
	public static void main(String[] args) {
		int[] scores = {96, 75, 86, 64, 11, 32};
		
		int sum = 0;
		for (int score: scores) {
			sum = sum + score;
		}
		System.out.println("점수 총합 : " + sum);
		
		double avg = (double) sum / scores.length;
		System.out.println("점수 평균 = " + avg);
	}
}
