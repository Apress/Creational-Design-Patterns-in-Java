package builder.demo4;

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
//		car.setType("Electric");

//		car.add("The body of an electric car is made.");
		car.parts.addLast("The body of an electric car is made.");
		
		return this;
	}

	@Override
	public Builder setMotor() {
//		car.setMotor("electric motors and batteries");
		car.parts.addLast("The electric motors and batteries are set.");
		return this;
	}

	@Override
	public Builder setSeats(int seatCount) {
//		car.setSeats(4);
		car.parts.addLast("Adjusted "+ seatCount +" seats in the car." );
		return this;
	}	
	
	// NOTE: The exhaust emission system is not needed
	// for the electric cars. So, we do not touch the
	// empty implementation of the parent class (Builder)
}