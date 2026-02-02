package appa.demo4;

import java.io.Serializable;

//SuppressWarnings("serial")
public class Model implements Serializable{
	public String modelName;
	public String color;
	
	public Model(String modelName, String color) {
		this.modelName = modelName;
		this.color = color;
	}
	
	@Override
	public String toString() {
		return modelName + ", Color:" + color;
	}
}

