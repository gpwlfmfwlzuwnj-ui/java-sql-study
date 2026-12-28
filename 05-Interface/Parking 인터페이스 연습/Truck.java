package Ch08.Remote.Parking;

public class Truck implements Vehicle{
	private String number;
	
	public Truck(String number) {
		this.number = number;
	}
	
	@Override
	public String getNumber() {
		return number;
	}
	
	@Override
	public int calculateFee(int hours) {
		return hours * 3000;
	}
}
