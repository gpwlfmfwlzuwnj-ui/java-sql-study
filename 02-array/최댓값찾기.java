package Ch05;

public class 최댓값찾기 {
	public static void main(String[] args) {
		int[] numbers = {12, 5, 30, 8, 21};
		int Max = 0;
		
		for(int i = 0; i < numbers.length; i++) {
			if(Max < numbers[i]) {
				Max = numbers[i];
			}
		}
		System.out.println("최댓값은? : " + Max);
	}
}
