package di.vehicles;

public class Bus implements Vehicle{
	
	private final String type;
    public Bus() {
        this.type= "bus";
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