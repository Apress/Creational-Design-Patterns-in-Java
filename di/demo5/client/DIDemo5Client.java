package di.demo5.client;

import di.vehicles.*;
import di.demo5.Driver;

class DIDemo5Client {

	public static void main(String[] args) {

		Vehicle vehicle = new Car();
		Driver driver = new Driver();
		driver.drive(vehicle, 100);

		// Creating a new vehicle
		vehicle = new Bus();
		// Letting the driver drive the new vehicle
		driver.drive(vehicle, 150);
	}
}
