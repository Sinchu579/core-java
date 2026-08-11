class ArtMaterial{

	String name;
	String brand;
	String type;
	String color;
	String size;
	String material;
	int quantity;
	String weight;
	String usage;
	double price;

	ArtMaterial(String name, String brand, String type, String color, String size, String material, int quantity, String weight, String usage, double price){
		System.out.println("\nArtMaterial constructor is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
		this.color = color;
		this.size = size;
		this.material = material;
		this.quantity = quantity;
		this.weight = weight;
		this.usage = usage;
		this.price = price;
	}

	public void getArtMaterialDetails(){
		System.out.println("artMaterial details started");
		System.out.println("The name is " + name);
		System.out.println("The brand is " + brand);
		System.out.println("The type is " + type);
		System.out.println("The color is " + color);
		System.out.println("The size is " + size);
		System.out.println("The material is " + material);
		System.out.println("The quantity is " + quantity);
		System.out.println("The weight is " + weight);
		System.out.println("The usage is " + usage);
		System.out.println("The price is " + price);
		System.out.println("artMaterial details ended");
	}

}
