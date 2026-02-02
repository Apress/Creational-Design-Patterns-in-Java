package factory.vehicles;

public abstract class Vehicle {
	protected String type = "vehicle";

	public void validate() {
		System.out.println("The " + this + " validation is completed.");
	}

	@Override
	public String toString() {
		return type;
	}
}
