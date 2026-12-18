package Ch05;

public class 특정값찾기 {
	public static void main(String[] args) {
		int[] numbers = {1, 4, 7, 9, 12};
		
		for(int i = 0; i < numbers.length; i++) {
			if (numbers[i] == 7) {
				System.out.println("7의 값이은 여기에 위치합니다 -> numbers[" + i + "]");
			}
		}
	}
}
