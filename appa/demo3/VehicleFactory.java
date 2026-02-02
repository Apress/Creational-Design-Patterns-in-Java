package appa.demo3;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import appa.demo1.product.RegularCar;
import appa.demo1.product.RegularMotorcycle;
import appa.demo1.product.SportsCar;
import appa.demo1.product.SportsMotorcycle;
import factory.vehicles.Vehicle;

public class VehicleFactory {

	private final static Map<String, Supplier<Vehicle>> vehicles = new HashMap<>();

//	// Register product types
//	public void addVehicle(String key, Supplier<Vehicle> creator) {
//		vehicles.put(key, creator);
//	}

//	// Create a product by key
//	public Vehicle createAndValidateVehicle(String key) {
//		Supplier<Vehicle> creator = vehicles.get(key);
//
//		if (creator == null) {
//			throw new IllegalArgumentException("No such vehicle type registered: " + key);
//		}
//		Vehicle vehicle = creator.get();
//		vehicle.validate();
//		return vehicle;
//	}
	static {
		vehicles.put("regular_car", RegularCar::new);
		vehicles.put("regular_motor", RegularMotorcycle::new);
		vehicles.put("sports_car", SportsCar::new);
		vehicles.put("sports_motor", SportsMotorcycle::new);
	}

//	// Get the vehicle
//	public Vehicle createAndValidateVehicle(String type) {
//		Vehicle vehicle = vehicles.get(type).get();
//		if (vehicle != null) {
//			vehicle.validate();
//		}
//		return vehicle;
//	}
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
