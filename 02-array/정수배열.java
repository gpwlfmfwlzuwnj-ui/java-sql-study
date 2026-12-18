package Ch05;

public class 정수배열 {
	public static void main(String[] args) {
		int[] numbers = new int[5];
		numbers[0] = 10;
		numbers[1] = 20;
		numbers[2] = 30;
		numbers[3] = 40;
		numbers[4] = 50;
		
		for(int i = 0; i < numbers.length; i++) {
			System.out.println("크기 5의 배열 출력 " + i + ": " + numbers[i]);
		}
	}
}
