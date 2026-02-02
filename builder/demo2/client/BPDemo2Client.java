package builder.demo2.client;

import builder.demo2.Builder;
import builder.demo2.ElectricCarBuilder;
import builder.demo2.RegularCarBuilder;
import builder.product.Car;

class BPDemo2Client {

	public static void main(String[] args) {
		System.out.println("*** Builder Pattern Demonstration.***\n");	

		// Making a regular car
		Builder builder = new RegularCarBuilder();
//		Director director = new Director(builder);
		Car car = builder
				.createEmptyCar()
				.setCarType()
				.setMotor()
				.setSeats()
				.addExhaustSystem()			
				.getCar();
		System.out.println("The car details:"+ car);

		System.out.println("============");
		// Making an electric car now.
		// Following the different sequence (setting the motor before the seats)		
		builder = new ElectricCarBuilder();
		car = builder
				.createEmptyCar()
				.setCarType()
				.setSeats() //Making seats before setting the motor now
				.setMotor()
				.getCar();
		System.out.println("The car details:"+ car);
		System.out.println("============");
	}
}
