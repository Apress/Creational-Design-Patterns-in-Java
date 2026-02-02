package factory.demo3.creator;

import factory.vehicles.Motorcycle;
import factory.vehicles.Vehicle;

public class MotorcycleFactory extends VehicleFactory {
	@Override
	protected Vehicle createVehicle() {
		return new Motorcycle();
	}
}