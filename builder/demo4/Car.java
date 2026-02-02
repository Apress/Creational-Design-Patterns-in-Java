package builder.demo4;

import java.util.LinkedList;

// This is the modified Car class

// The Car class represents the "Product" 
public class Car {

	private String type;
	private int seats;
	private String motor;
	// The exhaust emission is not needed for an electric car
	private boolean exhaustEmissionSystem;

	public LinkedList<String> parts = new LinkedList<String>();

	public void setExhaustEmissionSystem(boolean exhaustEmissionSystem) {
		this.exhaustEmissionSystem = exhaustEmissionSystem;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setSeats(int seats) {
		this.seats = seats;
	}

	public void setMotor(String motor) {
		this.motor = motor;
	}

	@Override
	public String toString() {
//		return "\n type=" + type + ", " + "\n seats=" + seats + "," + "\n motor=" + motor + ", "
//				+ "\n exhaustEmissionSystem=" + exhaustEmissionSystem;
		
		String details = "The car is constructed as follows:\n";
		for (String part : parts) {
			details+=part+"\n";
		}	
		return details;
	}
}
