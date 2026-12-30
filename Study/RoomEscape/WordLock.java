package ALL.RoomEscape;

public class WordLock implements Lock{
	private String answer;
	private String message;
	
	public WordLock(String answer, String message) {
		this.answer = answer;
		this.message = message;
	}
	
	public boolean open(String answer) {
		System.out.println("입력 : " + answer);
		if(answer.equals(this.answer)) {
			return true;
		} else {
			return false;
		}
	}
	public String getHint() {
		return message;
	}
}
