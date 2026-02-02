package builder.demo3;

public class RegularCarBuilder extends Builder {

//	private Car car;
//
//	@Override
//	public Builder createEmptyCar() {
//		car = new Car();
//		return this;
//	}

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
	public Builder setSeats(int seatCount) {
		car.setSeats(seatCount);
		return this;
	}

//	@Override
//	public Car getCar() {
//		return car;
//	}
}
