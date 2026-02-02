package builder.demo1;

import builder.product.Car;

public abstract class Builder {

	public abstract void createEmptyCar();

	public abstract void setCarType();

	public abstract void setSeats();

	public abstract void setMotor();

	// The exhaust emission system may not be needed for all cars
	public void addExhaustSystem() {
	}

	// To retrieve the constructed product.
	public abstract Car getCar();
}
