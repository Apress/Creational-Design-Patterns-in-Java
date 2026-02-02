 // Used in Q&A session (Q5.13)
package di.demo6.users;

import di.vehicles.Vehicle;

public class Mechanic implements VehicleUser {
	private Vehicle vehicle;

	@Override
	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public void drive(int speed) {
		System.out.println("After repairing, the mechanic can drive a " + vehicle.travel(speed));
	}
}
