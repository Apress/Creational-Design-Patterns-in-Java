package builder.demo1.client;

import builder.demo1.Builder;
import builder.demo1.Director;
import builder.demo1.ElectricCarBuilder;
import builder.demo1.RegularCarBuilder;
import builder.product.Car;

class BPDemo1Client {

	public static void main(String[] args) {
		System.out.println("*** Builder Pattern Demonstration.***\n");

		// Making a regular car
		Builder builder = new RegularCarBuilder();
		Director director = new Director(builder);
		Car car = director.buildCar();
		System.out.println("The car details:" + car);

		System.out.println("============");

		// Making an electric car now.
		builder = new ElectricCarBuilder();
		director.setBuilder(builder);
		car = director.buildCar();
		System.out.println("The car details:" + car);

		System.out.println("============");
//		// Used in Q&A 3.6
//		System.out.println("Making another electric car without seats");
//		Car car2 = director.buildCarWithoutSeats();
//		System.out.println("The car details:"+ car2);
//
//		 System.out.println(car == car2); // false
	}
}
