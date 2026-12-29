package ALL.Dragon_Slayer;

public class Main {
	public static void main(String[] args) {
		int Round = 1;
		int Dragon_hp = 100;
		int Team_hp = 50;
		
		Attacker[] AT = new Attacker[3];
		AT[0] = new Warrior();
		AT[1] = new Archer();
		AT[2] = new Priest();
		
		while(Dragon_hp > 0) {
			System.out.println("=== "+Round+"라운드 ==="); Round++;
			for(int i = 0; i < AT.length; i++) {
				Dragon_hp -= AT[i].attack();
				if(Dragon_hp < 0) {
					Dragon_hp = 0;
				}
				System.out.println("드래곤 체력 : " + Dragon_hp);
				if(Dragon_hp == 0) {
					break;
				}
				if(AT[i] instanceof Healer) {
					Healer heal = (Healer) AT[i];
					Team_hp += heal.heal();
					System.out.println("팀 체력 : " + Team_hp);
				}
			}
			if(Dragon_hp > 0) {
			Team_hp -= 40;
			System.out.println("드래곤: 불을 뿜는다");
			System.out.println("팀 체력: " + Team_hp);
			}
		}
		System.out.println("드래곤을 물리쳤다! 🎉");
	}
}
