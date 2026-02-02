package prototype.demo1.alt;

public abstract class Car implements Cloneable {
	protected Model model;
	protected double price;
	
	protected Car(Model model, double price) {
		this.model = model;
		this.price = price;
	}	
	// The copy constructor is used in this alternative demonstration
	public Car(Car targetCar)
	{
		this.model=new Model(targetCar.model.modelName,targetCar.model.color);
		this.price=targetCar.price;
        // Optional Step: Resetting customer-specific attributes so the cloned car
        // can be configured for a new customer, while company info remains unchanged
		this.resetModelAndPrice();
	}

//	// The clone() method was used in Demo1
//	@Override
//	public Car clone() throws CloneNotSupportedException {
//		// First, making a shallow copy
//		Car clonedCar = (Car) super.clone();
//		// For a deep copy, manually instantiate all the reference type(s)
//		// The following code will copy the existing model info as well.
//		 clonedCar.model = new Model(clonedCar.model.modelName, clonedCar.model.color);
//		// However, I'd like to reset the model info along with the price
//		 clonedCar.resetModelAndPrice();
//		return clonedCar;
//	}
	
	protected void resetModelAndPrice() {
		// Resetting the model
		this.model = new Model("Not defined", "Not set");
		// Resetting the price as well
		this.price = 0;
	}
	public abstract void updateCar(String modelName, String color, double price);	
}

