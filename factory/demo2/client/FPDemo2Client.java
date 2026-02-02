package factory.demo2.client;

import factory.vehicles.Vehicle;
import factory.demo2.SimpleVehicleFactory;

class FPDemo2Client {

	public static void main(String[] args) {
		System.out.println("Using the simple factory pattern.\n");
		Vehicle vehicle = createAndValidateVehicle("car");
		System.out.println("Your " + vehicle + " is now ready.");
		System.out.println("-----------");
		vehicle = createAndValidateVehicle("motorcycle");
		System.out.println("Your " + vehicle + " is now ready.");
	}

	private static Vehicle createAndValidateVehicle(String type) {
		Vehicle vehicle = SimpleVehicleFactory.createVehicle(type);
//		Vehicle vehicle = new SimpleVehicleFactory().createVehicle(type); // OK, but not recommended
		vehicle.validate();
		return vehicle;
	}
}
