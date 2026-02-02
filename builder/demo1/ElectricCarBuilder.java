package builder.demo1;

import builder.product.Car;

public class ElectricCarBuilder extends Builder {

	private Car car;

	@Override
	public void createEmptyCar() {
		car = new Car();
	}

	@Override
	public void setCarType() {
		car.setType("Electric");
	}

	@Override
	public void setMotor() {
		car.setMotor("electric motors and batteries");
	}

	@Override
	public void setSeats() {
		car.setSeats(4);
	}

	@Override
	public Car getCar() {
		return car;
	}

	// NOTE: The exhaust emission system is not needed
	// for the electric cars. So, we do not touch the
	// empty implementation of the parent class (Builder)
}