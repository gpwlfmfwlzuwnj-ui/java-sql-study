package Ch08.Remote.Parking;

public class ElectricCar implements Vehicle{
	private String number;
	
	public ElectricCar(String number) {
		this.number = number;
	}
	
	@Override
	public String getNumber() {
		return number;
	}
	
	@Override
	public int calculateFee(int hours) {
		return hours * (2000 / 2);
	}
}

