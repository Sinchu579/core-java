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

	ArtMaterial(String name){
		System.out.println("\nArtMaterial constructor 1 is invoked");
		this.name = name;
	}

	ArtMaterial(String name, String brand){
		System.out.println("\nArtMaterial constructor 2 is invoked");
		this.name = name;
		this.brand = brand;
	}

	ArtMaterial(String name, String brand, String type){
		System.out.println("\nArtMaterial constructor 3 is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
	}

	ArtMaterial(String name, String brand, String type, String color){
		System.out.println("\nArtMaterial constructor 4 is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
		this.color = color;
	}

	ArtMaterial(String name, String brand, String type, String color, String size){
		System.out.println("\nArtMaterial constructor 5 is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
		this.color = color;
		this.size = size;
	}

	ArtMaterial(String name, String brand, String type, String color, String size, String material){
		System.out.println("\nArtMaterial constructor 6 is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
		this.color = color;
		this.size = size;
		this.material = material;
	}

	ArtMaterial(String name, String brand, String type, String color, String size, String material, int quantity){
		System.out.println("\nArtMaterial constructor 7 is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
		this.color = color;
		this.size = size;
		this.material = material;
		this.quantity = quantity;
	}

	ArtMaterial(String name, String brand, String type, String color, String size, String material, int quantity, String weight){
		System.out.println("\nArtMaterial constructor 8 is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
		this.color = color;
		this.size = size;
		this.material = material;
		this.quantity = quantity;
		this.weight = weight;
	}

	ArtMaterial(String name, String brand, String type, String color, String size, String material, int quantity, String weight, String usage){
		System.out.println("\nArtMaterial constructor 9 is invoked");
		this.name = name;
		this.brand = brand;
		this.type = type;
		this.color = color;
		this.size = size;
		this.material = material;
		this.quantity = quantity;
		this.weight = weight;
		this.usage = usage;
	}

	ArtMaterial(String name, String brand, String type, String color, String size, String material, int quantity, String weight, String usage, double price){
		System.out.println("\nArtMaterial constructor 10 is invoked");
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

	ArtMaterial(String name, int quantity, double price){
		System.out.println("\nArtMaterial constructor 11 is invoked");
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}

	ArtMaterial(String name, String brand, int quantity, double price){
		System.out.println("\nArtMaterial constructor 12 is invoked");
		this.name = name;
		this.brand = brand;
		this.quantity = quantity;
		this.price = price;
	}

	ArtMaterial(String name, String type, String color, int quantity, double price){
		System.out.println("\nArtMaterial constructor 13 is invoked");
		this.name = name;
		this.type = type;
		this.color = color;
		this.quantity = quantity;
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