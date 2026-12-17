package Ch05;

public class ArrayCreateByValueListExmaple {
	public static void main(String[] args) {
		int [] scores;
		scores = new int[] {85, 64, 77};
		int sum1 = 0;
		
		for(int i = 0; i < 3; i++) {
			sum1 += scores[i];
		}
		System.out.println("합계는 : " + sum1);
		
		int sum2 = add(new int[] {85, 61, 77});
		System.out.println("합계는 : " + sum2);
		System.out.println();
	}
	
	public static int add(int[] scores) {
		int sum = 0;
		for(int i = 0; i < 3; i++) {
			sum += scores[i];
		}
		return sum;
	}
}
