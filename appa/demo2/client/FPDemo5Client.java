package appa.demo2.client;

import appa.demo1.product.RegularCar;
import appa.demo1.product.RegularMotorcycle;
import appa.demo1.product.SportsCar;
import appa.demo1.product.SportsMotorcycle;
import appa.demo2.VehicleFactory;
import factory.vehicles.Vehicle;

class FPDemo5Client {

	public static void main(String[] args) {
		System.out.println("The registry-based factory demonstration.\n");

		VehicleFactory factory = new VehicleFactory();

		// Register vehicle types
        factory.addVehicle("regular_car", RegularCar::new);
        factory.addVehicle("regular_motor", RegularMotorcycle::new);
        factory.addVehicle("sports_car", SportsCar::new);
        factory.addVehicle("sports_motor", SportsMotorcycle::new);

		// same as:
//		factory.addVehicle("regular_car", () -> new RegularCar());
//		factory.addVehicle("regular_motor", () -> new RegularMotorcycle());
//		factory.addVehicle("sports_car", () -> new SportsCar());
//		factory.addVehicle("sports_motor", () -> new SportsMotorcycle());

		// Create vehicles dynamically
		Vehicle vehicle = factory.createAndValidateVehicle("regular_car");
		System.out.println("Your " + vehicle + " is now ready.");
		System.out.println("-----------");

		vehicle = factory.createAndValidateVehicle("regular_motor");
		System.out.println("Your " + vehicle + " is now ready.");
		

		System.out.println("\n====================");

		vehicle = factory.createAndValidateVehicle("sports_car");
		System.out.println("Your " + vehicle + " is now ready.");
		System.out.println("-----------");
		vehicle = factory.createAndValidateVehicle("sports_motor");
		System.out.println("Your " + vehicle + " is now ready.");

	}

}
