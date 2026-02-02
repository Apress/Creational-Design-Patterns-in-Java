package di.demo3.client;

import di.vehicles.*;
import di.demo3.Driver;

class DIDemo3Client {

	public static void main(String[] args) {

		Vehicle vehicle = new Car();
		Driver driver = new Driver(vehicle);
		driver.drive(100);

		vehicle = new Bus();
		driver = new Driver(vehicle);
		driver.drive(150);
	}
}
