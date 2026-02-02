package di.vehicles;

public class Car implements Vehicle {
	private final String type;

	public Car() {
		this.type = "car";
	}

	@Override
	public String travel(int speed) {
		String msg = this + " at " + speed + " mph";
		return msg;
	}

	@Override
	public String toString() {
		return type;
	}
}
