package ALL.Dragon_Slayer;

public class Warrior implements Attacker{
	@Override
	public int attack() {
		System.out.println("전사: 검을 휘두른다");
		return 30;
	}
}
