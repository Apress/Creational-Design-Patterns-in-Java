package builder.demo1;

import builder.product.Car;

public class RegularCarBuilder extends Builder {

	private Car car;

	@Override
	public void createEmptyCar() {
		car = new Car();
	}

	@Override
	public void setCarType() {
		car.setType("Regular");
	}

	@Override
	public void setMotor() {
		car.setMotor("internal combustion engine (fueled by diesel)");
	}

	// The exhaust emission system is needed for regular cars
	@Override
	public void addExhaustSystem() {
		car.setExhaustEmissionSystem(true);
	}

	@Override
	public void setSeats() {
		car.setSeats(5);
	}

	@Override
	public Car getCar() {
		return car;
	}
}
