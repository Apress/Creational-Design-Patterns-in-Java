package builder.demo2;

import builder.product.Car;

public abstract class Builder {

	public abstract Builder createEmptyCar();

	public abstract Builder setCarType();

	public abstract Builder setSeats();

	public abstract Builder setMotor();

	// The exhaust emission system may not be needed for all cars
	public Builder addExhaustSystem() {
		return this;
	}
	// To retrieve the constructed product.
	public abstract Car getCar();
}
