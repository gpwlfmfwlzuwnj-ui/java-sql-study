package Ch06_Class;
import java.util.Arrays;

public class Box {
	String label = "기본";
	int[] dimensions = {1, 1, 1};

	Box() {
		
	}
	
	Box(String label) {
		this.label = label;
	}
	
	Box(String label, int[] dimensions) {
		this.label = label;
		if(dimensions == null) {
			this.dimensions = new int[] {0, 0, 0};
		} else {
			this.dimensions = Arrays.copyOf(dimensions, dimensions.length);
		}
	}
	public static void main(String[] args) {
		Box b1 = new Box();
		Box b2 = new Box("택배");
		
		int[] raw = {10, 20, 30};
		Box b3 = new Box("선물", raw);
		
		System.out.println(b1.label);
		System.out.println();
		System.out.println(b2.label);
		System.out.println();
		System.out.println(b3.label);
		System.out.println();
		for(int i = 0; i < raw.length; i++) {
			System.out.print(b3.dimensions[i]+" ");
		}
	}
}
