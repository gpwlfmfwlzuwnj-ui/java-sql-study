package Ch07;

public class Child1 extends Parent1{
	private String name;
	
	public Child1() {
		this("홍길동");
		System.out.println("Child() call");
	}
	
	public Child1(String name) {
		super(name);
		System.out.println("Child(String name) call");
	}
}
