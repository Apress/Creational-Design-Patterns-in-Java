package appa.demo2;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import factory.vehicles.Vehicle;

public class VehicleFactory {

	private final Map<String, Supplier<Vehicle>> vehicles = new HashMap<>();

	// Register product types
	public void addVehicle(String key, Supplier<Vehicle> creator) {
		vehicles.put(key, creator);
	}

	// Create a product by key
	public Vehicle createAndValidateVehicle(String key) {
		Supplier<Vehicle> creator = vehicles.get(key);

		if (creator == null) {
			throw new IllegalArgumentException("No such vehicle type registered: " + key);
		}
		Vehicle vehicle = creator.get();
		vehicle.validate();
		return vehicle;
	}
}
