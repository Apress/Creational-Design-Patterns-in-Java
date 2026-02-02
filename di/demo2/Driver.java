package di.demo2;

public class Driver {
	private Car car;

	public Driver(Car car) {
		this.car = car; // Injecting the car
	}

	public void drive(int speed) {
		System.out.println("The driver can drive a " + car.travel(speed));
	}
}
