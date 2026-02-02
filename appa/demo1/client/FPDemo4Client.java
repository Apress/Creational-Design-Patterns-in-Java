package appa.demo1.client;

import appa.demo1.creator.MotorcycleFactory;
import appa.demo1.creator.CarFactory;
import appa.demo1.creator.VehicleFactory;
import factory.vehicles.Vehicle;

class FPDemo4Client {

	public static void main(String[] args) {
		System.out.println("The parameterized factory method demonstration.\n");
		VehicleFactory factory= new CarFactory();
		Vehicle vehicle = factory.createAndValidateVehicle("regular");
		System.out.println("Your " + vehicle + " is now ready.");	
		
		System.out.println("-----------");
		vehicle = factory.createAndValidateVehicle("sports");
		System.out.println("Your " + vehicle + " is now ready.");	

		System.out.println("\n====================");

		factory = new MotorcycleFactory();
		vehicle = factory.createAndValidateVehicle("regular");
		System.out.println("Your " + vehicle + " is now ready.");	
		System.out.println("-----------");
		vehicle = factory.createAndValidateVehicle("sports");
		System.out.println("Your " + vehicle + " is now ready.");
	}
}
