package Ch06_Class.문제;

public class Character {
	private String name;
	private int hp;
	private static int totalCharacters = 0;
	
	public Character() {
		name = "초보자";
		hp = 100;
		totalCharacters += 1;
	}
	
	public Character(String name, int hp) {
		this.name = name;
		this.hp = hp;
		totalCharacters += 1;
	}
	
	public int getHp() {
		System.out.println("현재 체력은 : " + hp + "입니다.");
		return hp;
	}
	
	public void setHp(int hp) {
		if (hp <= 0) {
			hp = 0;
			this.hp = hp;
			System.out.println("음수 혹은 0이 입력되어 체력을 0으로 설정합니다.");
		} else {
			this.hp = hp;
			System.out.println("체력이 " + hp + "으로 설정됩니다.");
		}
	}
	
	public void heal() {
		this.hp += 20;
		System.out.println("20의 체력을 회복합니다.");
	}
	
	public void heal(int amount) {
		this.hp += amount;
	}
	
	public void showInfo() {
		System.out.println("이름 : " + name + "입니다.");
		System.out.println("체력 : " + hp + "입니다.");
	}
	
	public static void showTotalCharacters() {
		System.out.println("총 생성된 캐릭터는 : " + totalCharacters + "명 입니다.");
	}
	
	public static void main(String[] args) {
		Character c1 = new Character();
		c1.showInfo();
		Character c2 = new Character("전사", 150);
		c2.heal(50);
		c2.showInfo();
		c2.setHp(-30);
		c2.heal();
		c2.getHp();
		Character.showTotalCharacters();
	}
}
