package builder.demo3;

import builder.product.Car;

public abstract class Builder {

	// The createEmptyCar and getCar method implementations
	// are common in concrete builders in this implementation.
	// So, those are placed here. (The car variable is protected now)

	protected Car car;

	public Builder createEmptyCar() {
		car = new Car();
		return this;
	}

	public abstract Builder setCarType();

	public abstract Builder setSeats(int seatCount); // This method accepts a parameter now

	public abstract Builder setMotor();

	// The exhaust emission system may not be needed for all cars
	public Builder addExhaustSystem() {
		return this;
	}

	// To retrieve the constructed product.It is not abstract now.
	// public abstract Car getCar();
	public Car getCar() {
		return car;
	}
}
