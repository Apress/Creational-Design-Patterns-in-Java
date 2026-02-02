package builder.demo1;

import builder.product.Car;

// The director directs the steps to make the product (car).
public class Director {

	private Builder builder;

	public Director(Builder builder) {
		this.builder = builder;
	}
	
    // The director performs the steps in the following sequence and returns the constructed product:
    // create empty car->set car type-> set motor-> set seats->add exhaust system(if applicable)
	public Car buildCar() {
		builder.createEmptyCar(); // Always start with a new car
		builder.setCarType();
		builder.setMotor();
		builder.setSeats();
		builder.addExhaustSystem();
		return builder.getCar();
	}

	// Used in Q&A 3.6
	public Car buildCarWithoutSeats() {
		builder.createEmptyCar();// Always start with a new car
		builder.setCarType();
		builder.setMotor();
		//builder.setSeats(); // not setting seats any more
		builder.addExhaustSystem();
		return builder.getCar();
	}
	public void setBuilder(Builder builder)
	{
		this.builder=builder;
	}

}
