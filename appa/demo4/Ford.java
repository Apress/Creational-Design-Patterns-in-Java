package appa.demo4;

// Restricting the visibility of the Ford class.It is not public here.
// Since its parent class already implements 
// the Serializable interface, extending the Car class should be enough.

// import java.io.Serializable; // Not required here
// class Ford extends Car implements Serializable { // Not required here
//SuppressWarnings("serial")
class Ford extends Car {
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
