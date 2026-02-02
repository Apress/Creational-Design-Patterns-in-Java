package builder.demo2;

import builder.product.Car;

public class ElectricCarBuilder extends Builder {

	private Car car;

	@Override
	public Builder createEmptyCar() {
		car = new Car();
		return this;
	}

	@Override
	public Builder  setCarType() {
		car.setType("Electric");
		return this;
	}

	@Override
	public Builder setMotor() {
		car.setMotor("electric motors and batteries");
		return this;
	}

	@Override
	public Builder setSeats() {
		car.setSeats(4);
		return this;
	}

	@Override
	public Car getCar() {
		return car;
	}

	// NOTE: The exhaust emission system is not needed
	// for the electric cars. So, we do not touch the
	// empty implementation of the parent class (Builder)
}