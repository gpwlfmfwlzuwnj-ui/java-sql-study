package Ch06_Class;

public class Printer {
	void println(int x) {
		System.out.println(x);
	}
	
	void println(boolean x) {
		System.out.println("true");
	}
	
	void println(double x) {
		System.out.println(x);
	}
	
	void println(String name) {
		System.out.println(name);
	}
}



package Ch06_Class;

public class PrinterExample {
	public static void main(String[] args) {
		Printer printer = new Printer();
		printer.println(10);
		printer.println(true);
		printer.println(5.7);
		printer.println("홍길동");
	}
}

