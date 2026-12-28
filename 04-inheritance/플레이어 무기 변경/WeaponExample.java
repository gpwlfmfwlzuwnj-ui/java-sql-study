package Ch07.Ch07_문제.Weapon;

public class WeaponExample {
	public static void main(String[] args) {
		Player player = new Player("용사");
		player.changeWeapon(new Sword("롱소드"));  
		player.fight();   

		player.changeWeapon(new Bow("장궁"));   
		player.fight();                     
	}
}
