package appa.demo4;

import java.io.Serializable;

//SuppressWarnings("serial")
public abstract class Car implements Serializable {
	protected Model model;
	protected double price;

	public Car(Model model, double price) {
		this.model = model;
		this.price = price;
	}
	// No need to override the clone method anymore

	protected void resetModelAndPrice() {
		// Resetting the model
		this.model = new Model("Not defined", "Not set");
		// Resetting the price as well
		this.price = 0;
	}

	public abstract void updateCar(String modelName, String color, double price);
}
