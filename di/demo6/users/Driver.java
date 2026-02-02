package di.demo6.users;

import di.vehicles.Vehicle;

public class Driver implements VehicleUser {
	private Vehicle vehicle;

	@Override
	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public void drive(int speed) {
		System.out.println("The driver can drive a " + vehicle.travel(speed));
	}
}
