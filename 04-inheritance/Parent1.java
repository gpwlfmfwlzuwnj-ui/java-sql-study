package Ch07;

public class Parent1 {
	public String nation;
	
	public Parent1() {
		this("대한민국"); // 다음 생성자의 매개변수를 가리키는 역할을 수행한다
		System.out.println("Parent() call");
	}
	
	public Parent1(String nation) {
		this.nation = nation;
		System.out.println("Parent(String nation) call");
	}
}
