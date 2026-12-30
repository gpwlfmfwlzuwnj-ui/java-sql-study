package ALL.RoomEscape;

public class Main {
	public static void main(String[] args) {
		Lock[] locks = {
			new NumberLock(1234, "1부터 4까지"),
			new WordLock("java", "지금 배우는 언어"),
			new NumberLock(7, "행운의 숫자")
		};
		String[] answers = {"일이삼사", "1234", "python", "java", "7"};
		int current = 0;
		for(int i = 0; i < answers.length; i++) {
			if(locks[current].open(answers[i])) {
				System.out.println("철컥! 열렸어요");
				current++;
			} else {
				System.out.println("실패! 힌트: " + locks[current].getHint());
			}
		}
		if(current == locks.length) {
			System.out.println("방탈출 성공! ");
		}
	}
}
