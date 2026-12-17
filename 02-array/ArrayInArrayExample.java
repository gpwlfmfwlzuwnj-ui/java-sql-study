package Ch05;

public class ArrayInArrayExample {
	public static void main(String[] args) {
		
		
		int[][] MathScores = new int[2][3];
		for(int i = 0; i < MathScores.length; i++) {
			for(int j = 0; j < MathScores[i].length; j++) {
				System.out.println("MathScores" + "[" + i + "]" + "[" + j + "]" + "=" + MathScores[i][j]);
			}
		}
		System.out.println();
		
		int[][] englishScores = new int[2][];
		englishScores[0] = new int[2];
		englishScores[1] = new int[3];
		
		for(int i = 0; i < englishScores.length; i++) {
			for(int j = 0; j < englishScores[i].length; j++) {
				System.out.println("enlishScores["+i+"]["+j+"]="+englishScores[i][j]);
			}
		}
		System.out.println();
		
		int[][] javaScores = {{95, 88}, {65, 75}};
		for(int i = 0; i < javaScores.length; i++) {
			for(int j = 0; j < javaScores[i].length; j++) {
				System.out.println("javaScores[" + i + "][" + j + "]=" + javaScores[i][j]);
			}
		}
	}
}
