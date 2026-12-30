package ALL.convenience;

public class Main {
	public static void main(String[] args) {
		LunchBox box = new LunchBox();
		Situation[] situations = {
				box, new Drunk(), new Regular(), new Truck(),
				box, new Rush(), new Drunk(), new Regular(), new Drunk(), new Drunk()
		};
		Worker work = new Worker();
		
		for(int i = 0; i < situations.length; i++) {
			work.next();
			situations[i].happen(work);
			if(situations[i] instanceof Sellable) {
				Sellable se = (Sellable) situations[i];
				work.Sales(se.getSales());
			}
			System.out.println("체력: " + work.showEnergy() + " / 기분 : " + work.showMood());
			
			if(work.showEnergy() == 0 || work.showMood() == 0) {
				System.out.println("알바 포기...");
				break;
			}
		}
		System.out.println("총 매출 : " + work.showSales());
	}
}
