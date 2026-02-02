package appa.demo4;

import java.util.Map;
import java.util.HashMap;
import java.io.Serializable;
import org.apache.commons.lang3.SerializationUtils;

//SuppressWarnings("serial")
@SuppressWarnings("serial")
public class CarFactory implements Serializable {

	public static Map<String, Car> prototypes = new HashMap<>();
	static {
		// Will clone from a Maverick Ford car
		prototypes.put("ford", new Ford(new Model("Maverick", "Silver"), 25000));
		// Add other prototypes if any
	}

	public static Car getPrototypeOf(String car) {
		Car prototype = prototypes.get(car);
		if (prototype == null) {
			throw new IllegalArgumentException("Unknown car type: " + car);
		}
		// Utility one-liner deep copy
		Car clonedCar = SerializationUtils.clone(prototype);
		// Reset model and price
		clonedCar.resetModelAndPrice();
		return clonedCar;
	}

	// Optional method- added for flexibility to choose the reset option
	public static Car getPrototypeOf(String car, boolean reset) {
		Car prototype = prototypes.get(car);
		if (prototype == null) {
			throw new IllegalArgumentException("Unknown car type: " + car);
		}
		// Utility one-liner deep copy
		Car clonedCar = SerializationUtils.clone(prototype);
		// Reset model and price if required
		if (reset) {
			clonedCar.resetModelAndPrice();
		}
		return clonedCar;
	}
}
