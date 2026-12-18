package Ch05;

public class 이차원배열 {
	public static void main(String[] args) {
		int[][] numbers = {
			    {10, 20, 30},
			    {40, 50, 60},
			    {70, 80, 90}
			};
		
		int sum = 0;
		
		for(int i = 0; i < numbers.length; i++) {
			for(int j = 0; j < numbers[i].length; j++) {
				sum += numbers[i][j];
				
				System.out.print(numbers[i][j]+ " " );
			}
			System.out.println();
		}
		System.out.println("배열의 총합 : " + sum);
	}
}
