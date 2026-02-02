package factory.demo1.client;

import factory.vehicles.Vehicle;
import factory.vehicles.Car;
import factory.vehicles.Motorcycle;

class FPDemo1Client {

	public static void main(String[] args) {
		System.out.println("The client does not exercise a factory.\n");

		Vehicle vehicle = createAndValidateVehicle("car");
		System.out.println("Your " + vehicle + " is now ready.");

		System.out.println("-----------");

		vehicle = createAndValidateVehicle("motorcycle");	
		System.out.println("Your " + vehicle + " is now ready.");
	}

	private static Vehicle createAndValidateVehicle(String type) {
		Vehicle vehicle = null;
		if (type.equals("car")) {
			vehicle = new Car();
		} else if (type.equals("motorcycle")) {
			vehicle = new Motorcycle();
		} else {
			System.out.println("You can make either a car or a motorcycle.");
			throw new IllegalArgumentException("invalid argument: " + type);
		}
		vehicle.validate();
		return vehicle;
	}
}
