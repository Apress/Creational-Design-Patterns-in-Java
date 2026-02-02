package factory.demo2;

import factory.vehicles.Car;
import factory.vehicles.Motorcycle;
import factory.vehicles.Vehicle;

public class SimpleVehicleFactory {	
	// private SimpleVehicleFactory() {} // Uncomment this line, if you want
	public static Vehicle createVehicle(String type) {	
		Vehicle vehicle = null;
		if (type.equals("car")) {
			vehicle = new Car();
		}
		else if (type.equals("motorcycle")) {
			vehicle = new Motorcycle();
		}
		else {
			System.out.println("You can make either a car or a motorcycle.");
			throw new IllegalArgumentException("invalid argument: "+type); 
		}
		return vehicle;
	}
}
