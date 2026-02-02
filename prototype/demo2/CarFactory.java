package prototype.demo2;

import prototype.common.Car;
import prototype.common.Model;
import java.util.Map;
import java.util.HashMap;

public class CarFactory {

	public static Map<String, Car> prototypes = new HashMap<>();
	static {
		// Will clone from a Maverick Ford car
		prototypes.put("ford", new Ford(new Model("Maverick", "Silver"), 25000));
		// Add other prototypes if any
	}

	public static Car getPrototypeOf(String car) throws CloneNotSupportedException {
		Car getPrototype = prototypes.get(car);
		if (getPrototype == null) {
			throw new IllegalArgumentException("Unknown car type: " + car);
		}
		return getPrototype.clone();
	}
}
