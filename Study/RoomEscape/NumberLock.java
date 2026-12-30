package ALL.RoomEscape;

public class NumberLock implements Lock{
	private int answer;
	private String message;
	
	
	public NumberLock(int answer, String message) {
		this.answer = answer;
		this.message = message;
	}
	
	public boolean open(String answer) {
		  int ans = Integer.parseInt(answer);
		  if(ans == this.answer) {
				return true;
		  } else
		  		return false;
	}
	
	public String getHint() {
		return message;
	}
	
}
