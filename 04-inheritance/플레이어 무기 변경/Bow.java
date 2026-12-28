package Ch07.Ch07_문제.Weapon;

public class Bow extends Weapon{
	public Bow(String name) {
		super(name);
	}
	@Override
	public void attack(String nickname) {
		System.out.println(nickname + "가 " + name + "로 벱니다.");
	}
	
	public void reload() {
		System.out.println("장궁에서 화살을 다시 겁니다.");
	}
}
