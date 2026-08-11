class Rocket{

	String name;
	String country;
	String type;
	String color;
	String material;
	String size;
	String model;
	String fuel;
	String weight;
	String status;

	Rocket(String name, String country, String type, String color, String material, String size, String model, String fuel, String weight, String status){
		System.out.println("\nRocket constructor is invoked");
		this.name = name;
		this.country = country;
		this.type = type;
		this.color = color;
		this.material = material;
		this.size = size;
		this.model = model;
		this.fuel = fuel;
		this.weight = weight;
		this.status = status;
	}

	public void getRocketDetails(){
		System.out.println("rocket details started");
		System.out.println("The name is " + name);
		System.out.println("The country is " + country);
		System.out.println("The type is " + type);
		System.out.println("The color is " + color);
		System.out.println("The material is " + material);
		System.out.println("The size is " + size);
		System.out.println("The model is " + model);
		System.out.println("The fuel is " + fuel);
		System.out.println("The weight is " + weight);
		System.out.println("The status is " + status);
		System.out.println("rocket details ended");
	}

}