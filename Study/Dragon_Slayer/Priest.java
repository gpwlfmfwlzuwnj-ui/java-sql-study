package ALL.Dragon_Slayer;

public class Priest implements Attacker, Healer{
	public int attack() {
		System.out.println("사제: 지팡이로 때린다!");
		return 10;
	}
	
	public int heal() {
		System.out.println("사제: 치유의 빛!");
		return 20;
	}
}
