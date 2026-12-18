package Ch06_Class;

public class Student1Example {
	public static void main(String[] args) {
		Student1 st1 = new Student1("김우진", "20224405");
		
		System.out.println("이름 : " + st1.name);
		System.out.println("학번 : " + st1.studentId);
	}
}
