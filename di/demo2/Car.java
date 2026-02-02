package di.demo2;

public class Car {
	
	private final String type;

    public Car() {
        this.type= "car";
    }
	public String travel(int speed) {
		String msg = this + " at " + speed + " mph";
		return msg;
	}
	@Override
    public String toString() {
        return type;
    }
}
