package builder.demo4;

public abstract class Builder {	
	
	// The createNewCar and getCar method implementations
	// are common in concrete builders in this implementation.
	// So, those are placed here. (The car is protected now)

	protected Car car;	
	public Builder createEmptyCar() {
		car = new Car();
		return this;
	}

	public abstract Builder setCarType();

//	public abstract Builder setSeats();
	public abstract Builder setSeats(int seatCount); // This method accepts a parameter now

	public abstract Builder setMotor();

	// The exhaust emission system may not be needed for all cars
	public Builder addExhaustSystem() {
		car.parts.addLast("No emission sytem is needed for this car." );
		return this;
	}
	
	// To retrieve the constructed product.
	//public abstract Car getCar();
	
	// The following method is not abstract now.
		public Car getCar() {
			return car;
		}
}
