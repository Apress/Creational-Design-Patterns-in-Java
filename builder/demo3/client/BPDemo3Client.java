package builder.demo3.client;

import builder.demo3.Builder;
import builder.demo3.ElectricCarBuilder;
import builder.demo3.RegularCarBuilder;
import builder.product.Car;

class BPDemo3Client {

	public static void main(String[] args) {
		System.out.println("*** Builder Pattern Demonstration.***\n");	

		// Making a regular car
		Builder builder = new RegularCarBuilder();
		Car car = builder
				.createEmptyCar()
				.setCarType()
				.setMotor()
				.setSeats(5)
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
				.setSeats(4)
				.setMotor()
				.getCar();
		System.out.println("The car details:"+ car);
		System.out.println("============");
	}
}
