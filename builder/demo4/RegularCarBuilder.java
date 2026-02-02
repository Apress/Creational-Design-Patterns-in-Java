package builder.demo4;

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
//		car.setType("Regular");
		car.parts.addLast("The body of a regular car is made.");
		return this;
	}

	@Override
	public Builder setMotor() {
//		car.setMotor("internal combustion engine (fueled by diesel)");
		car.parts.addLast("The internal combustion engine (fueled by diesel) is set.");
		return this;
	}

	// The exhaust emission system is needed for regular cars
	@Override
	public Builder addExhaustSystem() {
//		car.setExhaustEmissionSystem(true);
		car.parts.addLast("An exhaust emission system is set." );
		return this;
	}

	@Override
	public Builder setSeats(int seatCount) {
//		car.setSeats(5);
		car.parts.addLast("Adjusted "+ seatCount +" seats in the car." );
		return this;
	}
}
