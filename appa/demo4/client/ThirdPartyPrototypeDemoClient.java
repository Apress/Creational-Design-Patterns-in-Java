package appa.demo4.client;

import appa.demo4.Car;
import appa.demo4.CarFactory;


class ThirdPartyPrototypeDemoClient {

//	public static void main(String[] args) throws CloneNotSupportedException {
	public static void main(String[] args) {
		
//		// Testing deep cloning with SerializationUtils.clone
//		String original = "Prototype";
//        String copy = SerializationUtils.clone(original);
//        System.out.println(original.equals(copy)); // true
//        System.out.println(original == copy);      // false
		
		
		System.out.println("***Prototype Pattern Demo-3***\n");
		System.out.println("Getting a Ford car with some default settings by cloning.");
//		Model model = new Model("Maverick", "Silver"); // Error, Model was not imported
//		Car initialCar = new Ford(model, 25000); // Error now

		Car clonedCar = CarFactory.getPrototypeOf("ford");
		
		
		System.out.println(clonedCar);
		System.out.println("============================");

		System.out.println("Updating the model and price of the cloned car now.");
		clonedCar.updateCar("Ranger", "Blue",40000);
		System.out.println("After update, here are the new car details:");
		System.out.println(clonedCar);
		System.out.println("============================");

		System.out.println("Getting another Ford car with some default settings by cloning.");
		Car clonedCar2 = CarFactory.getPrototypeOf("ford");// If reset is required
//		Car clonedCar2 = CarFactory.getPrototypeOf("ford",false);// If reset is not required
		System.out.println(clonedCar2);
		
	}

}
