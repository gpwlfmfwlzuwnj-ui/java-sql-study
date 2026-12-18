package Ch05;

public class 짝수만출력 {
	public static void main(String[] args) {
		int[] numbers = {3, 8, 12, 5, 7, 20};
		
		for(int i = 0; i < numbers.length; i++) {
			if (numbers[i] % 2 == 0) {
				System.out.println("짝수만 출력 : numbers[" + i + "] = " + numbers[i]);
			}
		}
	}
}
