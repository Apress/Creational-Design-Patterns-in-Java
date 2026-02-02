package appa.demo3.client;

import appa.demo3.VehicleFactory;
import factory.vehicles.Vehicle;

class FPDemo6Client {

	public static void main(String[] args) {
		System.out.println("The registry based factory demonstration contd.\n");

		VehicleFactory factory = new VehicleFactory();	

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
