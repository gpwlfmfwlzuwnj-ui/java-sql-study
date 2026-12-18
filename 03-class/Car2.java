package Ch06_Class;

public class Car2 {
	String model;
	String color = "미지정";
	int speed;
	
	Car2(String model){
		this.model = model;
	}
	
	Car2(String model, String color) {
		this.model = model;
		this.color = color;
	}
	
	Car2(String model, String color, int speed) {
		this.model = model;
		this.color = color;
		this.speed = speed;
	}
}
