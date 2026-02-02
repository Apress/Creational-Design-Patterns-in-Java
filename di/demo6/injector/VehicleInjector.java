package di.demo6.injector;

import di.demo6.users.VehicleUser;
import di.vehicles.Bus;
import di.vehicles.Car;

public class VehicleInjector {

	private VehicleInjector() {
	}

	public static void configureWithCar(VehicleUser user) {
		user.setVehicle(new Car());
	}

	public static void configureWithBus(VehicleUser user) {
		user.setVehicle(new Bus());
	}
}
