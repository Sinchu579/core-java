class SoftDrink{
	
	String name;
	String brand;
	String flavor;
	String color;
	String size;
	String type;
	String bottleType;
	String quantity;
	double price;
	String country;

	SoftDrink(String name){
		System.out.println("\nSoftDrink constructor 1 is invoked");
		this.name = name;
	}

	SoftDrink(String name, String brand){
		System.out.println("\nSoftDrink constructor 2 is invoked");
		this.name = name;
		this.brand = brand;
	}

	SoftDrink(String name, String brand, String flavor){
		System.out.println("\nSoftDrink constructor 3 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
	}

	SoftDrink(String name, String brand, String flavor, String color){
		System.out.println("\nSoftDrink constructor 4 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
	}

	SoftDrink(String name, String brand, String flavor, String color, String size){
		System.out.println("\nSoftDrink constructor 5 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
		this.size = size;
	}

	SoftDrink(String name, String brand, String flavor, String color, String size, String type){
		System.out.println("\nSoftDrink constructor 6 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
		this.size = size;
		this.type = type;
	}

	SoftDrink(String name, String brand, String flavor, String color, String size, String type, String bottleType){
		System.out.println("\nSoftDrink constructor 7 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
		this.size = size;
		this.type = type;
		this.bottleType = bottleType;
	}

	SoftDrink(String name, String brand, String flavor, String color, String size, String type, String bottleType, String quantity){
		System.out.println("\nSoftDrink constructor 8 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
		this.size = size;
		this.type = type;
		this.bottleType = bottleType;
		this.quantity = quantity;
	}

	SoftDrink(String name, String brand, String flavor, String color, String size, String type, String bottleType, String quantity, double price){
		System.out.println("\nSoftDrink constructor 9 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
		this.size = size;
		this.type = type;
		this.bottleType = bottleType;
		this.quantity = quantity;
		this.price = price;
	}

	SoftDrink(String name, String brand, String flavor, String color, String size, String type, String bottleType, String quantity, double price, String country){
		System.out.println("\nSoftDrink constructor 10 is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
		this.size = size;
		this.type = type;
		this.bottleType = bottleType;
		this.quantity = quantity;
		this.price = price;
		this.country = country;
	}

	SoftDrink(String name, double price){
		System.out.println("\nSoftDrink constructor 11 is invoked");
		this.name = name;
		this.price = price;
	}

	SoftDrink(String name, String brand, double price){
		System.out.println("\nSoftDrink constructor 12 is invoked");
		this.name = name;
		this.brand = brand;
		this.price = price;
	}

	SoftDrink(String name, String flavor, String quantity, double price){
		System.out.println("\nSoftDrink constructor 13 is invoked");
		this.name = name;
		this.flavor = flavor;
		this.quantity = quantity;
		this.price = price;
	}

	public void getSoftDrinkDetails(){
		System.out.println("softDrink details started");
		System.out.println("The name is " + name);
		System.out.println("The brand is " + brand);
		System.out.println("The flavor is " + flavor);
		System.out.println("The color is " + color);
		System.out.println("The size is " + size);
		System.out.println("The type is " + type);
		System.out.println("The bottleType is " + bottleType);
		System.out.println("The quantity is " + quantity);
		System.out.println("The price is " + price);
		System.out.println("The country is " + country);
		System.out.println("softDrink details ended");
	}
}