package Ch06_Class;

public class MemberService {	
	boolean login(String name, String password) {
		if (name == "hong" && password == "12345") {
			return true;
		} else {
			return false;
		}
	}
	
	void logout(String name) {
		if(name == "hong") {
			System.out.println("로그아웃 되었습니다.");
		} else {
			System.out.println("이름에 맞는 사용자가 업습니다.");
		}
	}
}




package Ch06_Class;

public class MemberServiceExample {
	public static void main(String[] args) {
		MemberService memberService = new MemberService();
		boolean result = memberService.login("hong", "12345");
		if(result) {
			System.out.println("로그인 되었습니다.");
			memberService.logout("hong");
		} else {
			System.out.println("id 또는 password가 올바르지 않습니다.");
		}
	}
}
