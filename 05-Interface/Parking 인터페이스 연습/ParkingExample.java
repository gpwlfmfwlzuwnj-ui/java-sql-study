package Ch08.Remote.Parking;

public class ParkingExample {
	public static void main(String[] args) {
		int total = 0;
		
		Vehicle[] v = new Vehicle[3];
		int[] hours = {2, 3, 4};
		v[0] = new Car("11가 1111");
		v[1] = new Truck("22나 2222");
		v[2] = new ElectricCar("33다 3333");
		
		for(int i = 0; i < v.length; i++) {
			System.out.println(v[i].getNumber() + " : " + v[i].calculateFee(hours[i]) + "원");
			total += v[i].calculateFee(hours[i]);
		}
		System.out.println("총 요금 : " + total + "원");
	}
}
