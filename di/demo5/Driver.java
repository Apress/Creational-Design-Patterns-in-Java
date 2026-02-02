package di.demo5;

import di.vehicles.Vehicle;

public class Driver {
	public void drive(Vehicle vehicle, int speed) {
		System.out.println("The driver can drive a " + vehicle.travel(speed));
	}
}
