package prototype.demo1;

import prototype.common.Car;
import prototype.common.Model;

public class Ford extends Car {
	private String company;

	public Ford(Model model, double price) {
		super(model, price);
		company = "Ford";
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
