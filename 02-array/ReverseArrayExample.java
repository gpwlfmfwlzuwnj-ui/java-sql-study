package Ch05;

import java.util.Arrays;

public class ReverseArrayExample {
	public static void main(String[] args) {
		String[] fruits = {"사과", "바나나", "포도", "키위"};
		
		System.out.println("원래의 배열 : " + Arrays.toString(fruits));
		
		int left = 0;
		int right = fruits.length - 1;
		
		while(left < right) {
			String temp = fruits[left];
			fruits[left] = fruits[right];
			fruits[right] = temp;
			
			left++;
			right--;
		}
		
		System.out.println("뒤집힌 배열 : " + Arrays.toString(fruits));
	}
}
