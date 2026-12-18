package Ch05;

public class 배열복사 {
	public static void main(String[] args) {
		String[] arrString = {"바나나", "사과", "포도", "배", "키위"};
		String[] arrString1 = new String[arrString.length];
		
		for(int i = 0; i < arrString.length; i++) {
			arrString1[i] = arrString[i];
			
			System.out.println("배열 복사 : " + arrString[i]);
		}
	}
}
