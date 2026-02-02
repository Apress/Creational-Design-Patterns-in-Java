package builder.demo3;

public class ElectricCarBuilder extends Builder {

//	private Car car;
//
//	@Override
//	public Builder createEmptyCar() {
//		car = new Car();
//		return this;
//	}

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
	public Builder setSeats(int seatCount) {
		car.setSeats(seatCount);
		return this;
	}
	

//	@Override
//	public Car getCar() {
//		return car;
//	}

	// NOTE: The exhaust emission system is not needed
	// for the electric cars. So, we do not touch the
	// empty implementation of the parent class (Builder)
}