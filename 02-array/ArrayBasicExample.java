package Ch05; //

public class ArrayBasicExample {
	public static void main(String[] args) {
		int[] scores = {85, 94, 33, 52, 11};
		for (int i = 0; i < scores.length; i++) {
			System.out.println(i + "번 인덱스 " + scores[i]);
		}
		
		int sum = 0;
		for (int score : scores) {
			sum += score;
		}
		
		double average = (double) sum / scores.length;
		System.out.println("합계 : " + sum + " 평균 : " + average);
	}
}
