package Ch07.Ch07_문제.Weapon;

public class Player {
	private String nickname;
	Weapon weapon;                      
	
	public Player(String nickname) {
		this.nickname = nickname;
	}

	void changeWeapon(Weapon weapon) {  
		this.weapon = weapon;
	}

	void fight() {
		weapon.attack(nickname);   

		if (weapon instanceof Bow) {
			Bow bow = (Bow) weapon;   
			bow.reload();
		}
	}
}
