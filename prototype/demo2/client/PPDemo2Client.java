package prototype.demo2.client;

import prototype.common.Car;
//import prototype.common.Model;
import prototype.demo2.CarFactory;

class PPDemo2Client {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("***Prototype Pattern Demo-2***\n");
		System.out.println("Getting a Ford car with some default settings by cloning.");
//        Model model = new Model("Maverick", "Silver"); // Error now (Model class is not imported here)
//		Car initialCar = new Ford(model, 25000); // Error now even if you import the Model class

		Car clonedCar = CarFactory.getPrototypeOf("ford");
		System.out.println(clonedCar);
		System.out.println("============================");

		System.out.println("Updating the model and price of the cloned car now.");
		clonedCar.updateCar("Ranger", "Blue",40000);
		System.out.println("After update, here are the new car details:");
		System.out.println(clonedCar);
		System.out.println("============================");

		System.out.println("Getting another Ford car with some default settings by cloning.");
		Car clonedCar2 = CarFactory.getPrototypeOf("ford");
		System.out.println(clonedCar2);
	}

}
