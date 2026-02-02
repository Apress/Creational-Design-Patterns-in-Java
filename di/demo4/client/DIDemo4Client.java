package di.demo4.client;

import di.vehicles.*;
import di.demo4.Driver;

class DIDemo4Client {

	public static void main(String[] args) {

		Vehicle vehicle = new Car();
		Driver driver = new Driver();
		driver.setVehicle(vehicle);
		driver.drive(100);
//		if (driver.getVehicle() != null) {
//			driver.drive(100);
//		}

		// Creating a new vehicle
		vehicle = new Bus();
		// Letting the driver drive the new vehicle
		driver.setVehicle(vehicle);
		driver.drive(150);

	}

}
