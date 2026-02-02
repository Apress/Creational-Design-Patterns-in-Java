package di.demo2.client;

import di.demo2.Car;
import di.demo2.Driver;

class DIDemo2Client {
	public static void main(String[] args) {
		Car car = new Car();
		Driver driver = new Driver(car);
		driver.drive(100);
	}
}
