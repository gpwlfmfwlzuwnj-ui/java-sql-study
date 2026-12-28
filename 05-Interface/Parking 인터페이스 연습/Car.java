package Ch08.Remote.Parking;

public class Car implements Vehicle{
	private String number;
	
	public Car(String number) {
		this.number = number;
	}
	
	@Override
	public String getNumber() {
		return number;
	}
	
	@Override
	public int calculateFee(int hours) {
		 return hours * 2000;
	}
}
