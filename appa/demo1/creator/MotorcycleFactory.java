package appa.demo1.creator;

import appa.demo1.product.RegularMotorcycle;
import appa.demo1.product.SportsMotorcycle;
import factory.vehicles.Vehicle;

public class MotorcycleFactory extends VehicleFactory {
	@Override
	protected Vehicle createVehicle(String type) {
		Vehicle vehicle = null;
		if (type.equals("regular")) {
			vehicle = new RegularMotorcycle();
		} else if (type.equals("sports")) {
			vehicle = new SportsMotorcycle();
		} else {
			throw new IllegalArgumentException("Invalid argument: " + type);
		}
		return vehicle;
	}
}