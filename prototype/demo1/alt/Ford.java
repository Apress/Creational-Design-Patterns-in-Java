package prototype.demo1.alt;

public class Ford extends Car {
	private String company="Ford";

	public Ford(Model model, double price) {
		super(model, price);
		//company = "Ford";
	}
	// For experimenting with the copy constructor
	public Ford(Car targetCar)
	{
		super(targetCar);
		//this.company="Ford";
	}

	@Override
	public void updateCar(String modelName, String color, double price) {
		this.model.modelName=modelName;
		this.model.color=color;
		this.price = price;		
	}

	@Override
	public String toString() {
		return "Company:" + company + ", Model: " + model + ", Price:" + price + "\n";
	}
}
