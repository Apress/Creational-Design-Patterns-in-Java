package builder.demo4.client;

import builder.demo4.Builder;
import builder.demo4.Car;
import builder.demo4.ElectricCarBuilder;
import builder.demo4.RegularCarBuilder;

class BPDemo4Client {

	public static void main(String[] args) {
		System.out.println("*** Builder Pattern Demonstration.***\n");

		// Making a regular car
		Builder builder = new RegularCarBuilder();
//		Director director = new Director(builder);
		Car car = builder.createEmptyCar()
				.setCarType()
				.setMotor()
				.setSeats(5)
				.addExhaustSystem()
				.getCar();
		System.out.println(car);


		System.out.println("============");

		// Making an electric car now.
		// Following the different sequence (setting the motor before the seats)		
		builder = new ElectricCarBuilder();
		car = builder
				.createEmptyCar()
				.setCarType()				
				.setSeats(4)
				.setMotor()
				.getCar();	
		System.out.println(car);
		System.out.println("============");

	}

}
