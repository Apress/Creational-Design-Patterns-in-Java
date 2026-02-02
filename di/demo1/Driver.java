package di.demo1;

public class Driver {
	private Car car;

	public Driver() {
		car = new Car();
	}

	public void drive(int speed) {
		System.out.println("The driver can drive a " + car.travel(speed));		
	}
}
