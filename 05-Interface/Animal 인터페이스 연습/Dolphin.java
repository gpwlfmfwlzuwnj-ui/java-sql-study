package Ch08.Remote.Animal;

public class Dolphin implements Swimmable{
	@Override
	public void swim() {
		System.out.println("돌고래가 헤엄칩니다.");
	}
	@Override
	public void rest() {
		System.out.println("돌고래가 물속에서 쉽니다.");
	}
}
