package appa.demo1.creator;

import appa.demo1.product.RegularCar;
import appa.demo1.product.SportsCar;
import factory.vehicles.Vehicle;

public class CarFactory extends VehicleFactory {
	@Override
	protected Vehicle createVehicle(String type) {
		Vehicle vehicle = null;
		if (type.equals("regular")) {
			vehicle = new RegularCar();
		} else if (type.equals("sports")) {
			vehicle = new SportsCar();
		} else {
			throw new IllegalArgumentException("Invalid argument: " + type);
		}
		return vehicle;
	}
}
