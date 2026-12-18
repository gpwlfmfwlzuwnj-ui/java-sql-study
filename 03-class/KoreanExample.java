package Ch06_Class;

public class KoreanExample {
	public static void main(String[] args) {
		Korean p1 = new Korean("김우진", "020416-3616822");
		System.out.println("이름 : " + p1.name);
		System.out.println("주민등록번호 : " + p1.ssn);
		
		Korean p2 = new Korean("홍길동", "910924-1111222");
		System.out.println("이름 : " + p2.name);
		System.out.println("주민등록번호 : " + p2.ssn);
	}
}
