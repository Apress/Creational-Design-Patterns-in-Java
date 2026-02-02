package factory.demo3.client;

import factory.demo3.creator.VehicleFactory;
import factory.demo3.creator.CarFactory;
import factory.demo3.creator.MotorcycleFactory;
import factory.vehicles.Vehicle;

class FPDemo3Client {

	public static void main(String[] args) {
		System.out.println("Using the Factory Method pattern.\n");
		VehicleFactory factory= new CarFactory();
		Vehicle vehicle = factory.createAndValidateVehicle();
		System.out.println("Your " + vehicle + " is now ready.");	
		System.out.println("-----------");
		factory = new MotorcycleFactory();
	    vehicle = factory.createAndValidateVehicle();
	    System.out.println("Your " + vehicle + " is now ready.");
	}
}
