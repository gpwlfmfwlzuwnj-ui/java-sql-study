package Ch05;

import java.util.Arrays;

public class TwoArrayExample {
	public static void main(String[] args) {
		String[] students = {"민수", "철수", "우진"};
		int[][] grades = {
			{90, 85, 22},
			{65, 86, 47},
			{87, 66, 75}
		};
		
		System.out.println(grades.length);
		
		for(int j = 0; j < grades.length; j++) {
			System.out.println(students[j] + "의 점수 : " + Arrays.toString(grades[j]));
		}
		
		for (int i = 0; i < grades.length; i++) {
			int total = 0;
			for (int score: grades[i]) {
				total += score;
			}
			double avg = (double) total / grades[i].length;
			System.out.printf("%s - 총점: %d, 평균: %.1f%n", students[i], total, avg);
		}
	}
}
