package factory.demo3.creator;

import factory.vehicles.Vehicle;

public abstract class VehicleFactory {
	public Vehicle createAndValidateVehicle() {
		Vehicle vehicle = createVehicle();
		vehicle.validate();
		return vehicle;
	}

	// This is the "factory method". Notice that I defer the
	// instantiation process to the subclasses.
	protected abstract Vehicle createVehicle();
}
