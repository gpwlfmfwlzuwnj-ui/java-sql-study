package Ch05;

public class ArrayCreateByNewExample {
	public static void main(String[] args) {
		int i;
		int[] arr1 = new int[4];
		for(i = 0; i < 3; i++) {
			System.out.println("i : " + arr1[i]);
		}
		arr1[0] = 10;
		arr1[1] = 20;
		arr1[2] = 30;
		
		for(i = 0; i < 4; i++) {
		System.out.println("i : " + arr1[i]);
		} // 배열 길이 3에서 4로 바꿔보기
		
		String[] arr2 = new String[3];
		for(i = 0; i < 3; i++) { // 만약 for 구문을 사용할 때 i는 위의 for i와 겹쳐도되는 것인가??ㄴ
			System.out.println("i : " + arr2[i]);
		}
		
		arr2[0] = "홍길동";
		arr2[1] = "김우진";
		// 만약 arr2[2]를 안넣게 된다면
		for(i = 0; i < 3; i++) { 
			System.out.println("i : " + arr2[i]);
		}
		
		double[] arr3 = new double[3];
		for(i = 0; i < 3; i++) {
			System.out.println("i : " + arr3[i]);
		}
		
		arr3[0] = 1.1;
		arr3[1] = 2.2;
		arr3[2] = 3; // 그냥 정수로 넣어보기
		
		for(i = 0; i < 3; i++) {
			System.out.println("i : " + arr3[i]);
		}
	}
}
