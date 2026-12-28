package Ch08.Remote.Animal;

public interface Swimmable {
	void swim();
	
	default void rest() {
		System.out.println("물 위에서 쉽니다.");
	}
}
