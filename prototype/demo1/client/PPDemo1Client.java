package prototype.demo1.client;

import prototype.common.Model;
import prototype.common.Car;
import prototype.demo1.Ford;

class PPDemo1Client {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("***Prototype Pattern Demo***\n");
		// Deciding a model
		Model model = new Model("Maverick", "Silver");
		// First, creating a Ford instance
		Car initialCar = new Ford(model, 25000);
		System.out.println("The initial car details:");
		System.out.println(initialCar);

		System.out.println("Getting another Ford car with some default settings by cloning.");
		Car clonedCar = initialCar.clone();	
		System.out.println("The cloned car details:");
		System.out.println(clonedCar);
		System.out.println("============================");

		// Discussing the problem of shallow copy/ advantage of deep copy
		System.out.println("Updating the cloned car now.");
		clonedCar.updateCar("Ranger", "Blue", 40000);
		System.out.println("\nVerifying the change effect on both cars...");
		System.out.println("Here is the initial car details:");
		System.out.println(initialCar);
		System.out.println("Here are the cloned car details:");
		System.out.println(clonedCar);
		System.out.println("============================");

		System.out.println("Updating the initial car now.");
		initialCar.updateCar("F-150", "Red", 50000);
		System.out.println("\nOnce again,verifying the change effect...");
		System.out.println("The initial car details:");
		System.out.println(initialCar);
		System.out.println("The cloned car details:");
		System.out.println(clonedCar);

	}
}
