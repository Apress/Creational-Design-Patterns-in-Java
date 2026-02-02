package di.demo6.client;

import di.demo6.users.*;
import di.demo6.injector.VehicleInjector;

class DIDemo6Client {

	public static void main(String[] args) {
		Driver driver = new Driver();
        // Let the driver drive a car 
		VehicleInjector.configureWithCar(driver);
        driver.drive(100);

        // Let the driver drive a bus
        VehicleInjector.configureWithBus(driver);
        driver.drive(150);

//        // Used in Q&A session (Q5.13)
//        System.out.println("====================");
//       
//        Mechanic mechanic = new Mechanic();
//        // Let the mechanic drive a car    
//        VehicleInjector.configureWithCar(mechanic);
//        mechanic.drive(200);
//
//        // Let the mechanic drive a bus
//        VehicleInjector.configureWithBus(mechanic);
//        mechanic.drive(250);


	}

}
