package builder.product;

// The Car class represents the "Product" 
public class Car {

	private String type;
	private int seats;
	private String motor;
	// The exhaust emission is not needed for an electric car
	private boolean exhaustEmissionSystem;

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

//	@Override
//	public String toString() {
//		return "\n type=" + type + ", " + "\n seats=" + seats + "," + "\n motor=" + motor + ", "
//				+ "\n exhaustEmissionSystem=" + exhaustEmissionSystem;
//	}
	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    sb.append("\n type=").append(type).append(",")
	        .append("\n seats=").append(seats).append(",")
	        .append("\n motor=").append(motor).append(",")
	        .append("\n exhaustEmissionSystem=").append(exhaustEmissionSystem);
	    return sb.toString();
	}
}
