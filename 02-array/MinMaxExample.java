package Ch05;

public class MinMaxExample {
	public static void main(String[] args) {
		int[] numbers = {42, 17, 79, 44, 12};
		
		int min = numbers[0];
		int max = numbers[0];
		
		for(int num : numbers) {
			if (num < min) {
				min = num;
			}
			if (num > max) {
				max = num;
			}
		}
		
		System.out.println("최대값 : " + max);
		System.out.println("최솟값 : " + min);
	}
}
