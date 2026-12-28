package Ch07.Ch07_문제.Weapon;

public class Sword extends Weapon{
	public Sword(String name) {
		super(name);
	}
	@Override
	public void attack(String nickname) {
		System.out.println(nickname + "가 " + name + "으로 쏩니다.");
	}
}
