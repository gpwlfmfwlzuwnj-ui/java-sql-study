package Ch05;

import java.util.Arrays;

public class ArraysUtilityExample {
	public static void main(String[] args) {
		int[] original = {23, 33, 74, 12, 32};
		
		int[] copied = Arrays.copyOf(original, original.length);
		
		Arrays.sort(copied);
		System.out.println("정렬된 배열 : " + Arrays.toString(copied));
		
		int index = Arrays.binarySearch(copied, 32);
		System.out.println("32의 인덱스 : " + index);
	}
}
