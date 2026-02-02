package di.demo3;

import di.vehicles.Vehicle;

public class Driver {
	private Vehicle vehicle;

	public Driver(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public void drive(int speed) {
		System.out.println("The driver can drive a " + vehicle.travel(speed));
	}
}
