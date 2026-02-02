package builder.demo2;

import builder.product.Car;

public class RegularCarBuilder extends Builder {

	private Car car;

	@Override
	public Builder createEmptyCar() {
		car = new Car();
		return this;
	}

	@Override
	public Builder setCarType() {
		car.setType("Regular");
		return this;
	}

	@Override
	public Builder setMotor() {
		car.setMotor("internal combustion engine (fueled by diesel)");
		return this;
	}

	// The exhaust emission system is needed for regular cars
	@Override
	public Builder addExhaustSystem() {
		car.setExhaustEmissionSystem(true);
		return this;
	}

	@Override
	public Builder setSeats() {
		car.setSeats(5);
		return this;
	}

	@Override
	public Car getCar() {
		return car;
	}
}
