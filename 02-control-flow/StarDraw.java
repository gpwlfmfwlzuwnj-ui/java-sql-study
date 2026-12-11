public class StraDraw {
	public static void main(String[] args) {

		for (int i = 1; i <= 5; i++) {
			for (int j = 0; j < 5 - i; j++) {
				System.out.print(" ");
			}

			for (int k = 0; k < i; k++) {
				System.out.print("*");
				System.out.print("*");
			}
				System.out.print(" ");
			
			System.out.println();
		}
		for (int h = 1; h <= 5; h++) {
			for (int u = 0; u < h; u++) {
				System.out.print(" ");
			}
			
			for (int g = 0; g < 5 - h	; g++) {
				System.out.print("*");
				System.out.print("*");
			}
			System.out.println();
		}
	}




public class IfDiceExample {
	public static void main(String[] args) {
		int num = (int) (Math.random() * 6) + 1;
		
		if(num == 1) {
			System.out.println("1번이 나왔습니다.");
		}
		else if(num == 2) {
			System.out.println("2번이 나왔습니다.");
		}
		else if(num == 3) {
			System.out.println("3번이 나왔습니다.");
		}
		else if(num == 4) {
			System.out.println("4번이 나왔습니다.");
		}
		else if(num == 5) {
			System.out.println("5번이 나왔습니다.");
		}
		else if(num == 6) {
			System.out.println("6번이 나왔습니다.");
		}
	}
}



public class finalllll {
	public static void main(String[] args) {
		String stars = "";
		for (int i = 1; i < 5; i++) {
			stars += "*";
			System.out.println(stars);
		}
	}
}

package Ch04;
}
