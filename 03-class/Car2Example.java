package Ch06_Class;

public class Car2Example {
	public static void main(String[] args) {
		Car2 car1 = new Car2("Sonata");
		Car2 car2 = new Car2("Avante", "흰색");
		Car2 car3 = new Car2("K5", "검정", 120);
		
		System.out.println("첫 번째 자동차");
		System.out.println("모델명 : " + car1.model);
		System.out.println("색상 : " + car1.color);
		System.out.println("속도 : " + car1.speed);
		System.out.println();
		
		System.out.println("두 번째 자동차");
		System.out.println("모델명 : " + car2.model);
		System.out.println("색상 : " + car2.color);
		System.out.println("속도 : " + car2.speed);
		System.out.println();
		
		System.out.println("세 번째 자동차");
		System.out.println("모델명 : " + car3.model);
		System.out.println("색상 : " + car3.color);
		System.out.println("속도 : " + car3.speed);
		System.out.println();
	}
}
