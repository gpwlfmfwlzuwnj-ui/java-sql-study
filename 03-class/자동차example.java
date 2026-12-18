package Ch06_Class;

public class 자동차example {
	public static void main(String[] args) {
		자동차 Car1 = new 자동차("Sonata", "검정", 100);
		자동차 Car2 = new 자동차("Avante", "흰색", 80);
		
		System.out.println("첫 번째 자동차");
		System.out.println(Car1.model);
		System.out.println(Car1.color);
		System.out.println(Car1.speed);
		System.out.println();
		
		System.out.println("두 번째 자동차");
		System.out.println(Car2.model);
		System.out.println(Car2.color);
		System.out.println(Car2.speed);
		
	}
}
