package factory.demo3.creator;

import factory.vehicles.Car;
import factory.vehicles.Vehicle;

public class CarFactory extends VehicleFactory {
	@Override
	protected Vehicle createVehicle() {
		return new Car();
	}
}
