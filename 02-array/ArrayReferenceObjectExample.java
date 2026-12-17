package Ch05;

public class ArrayReferenceObjectExample {
	public static void main(String[] args) {
		String [] strArray = new String[3];
		strArray[0] = "Java";
		strArray[1] = "Java";
		strArray[2] = new String("Java");
		// 여기서 ==로 비교를 하게되면 글자가 같은지를 확인하는 것이 아닌 가진 주소가 같은지를 확인하는 것
		
		System.out.println(strArray[0] == strArray[1]);
		System.out.println(strArray[1] == strArray[2]);
		System.out.println(strArray[0].equals(strArray[2]));
	}
}
