class ArtMaterialRunner{

	public static void main(String art[]){

		ArtMaterial a = new ArtMaterial("Color Pencil");
		a.getArtMaterialDetails();

		ArtMaterial a1 = new ArtMaterial("Water Color", "Camel");
		a1.getArtMaterialDetails();

		ArtMaterial a2 = new ArtMaterial("Sketch Pen", "Classmate", "Pen");
		a2.getArtMaterialDetails();

		ArtMaterial a3 = new ArtMaterial("Oil Pastel", "Camlin", "Pastel", "Multicolor");
		a3.getArtMaterialDetails();

		ArtMaterial a4 = new ArtMaterial("Drawing Book", "Classmate", "Book", "White", "Large");
		a4.getArtMaterialDetails();

		ArtMaterial a5 = new ArtMaterial("Paint Brush", "Camel", "Brush", "Brown", "Medium", "Wood");
		a5.getArtMaterialDetails();

		ArtMaterial a6 = new ArtMaterial("Color Pencil", "Camlin", "Pencil", "Multicolor", "Small", "Wood", 12);
		a6.getArtMaterialDetails();

		ArtMaterial a7 = new ArtMaterial("Water Color", "Camel", "Paint", "Multicolor", "Medium", "Liquid", 10, "200g");
		a7.getArtMaterialDetails();

		ArtMaterial a8 = new ArtMaterial("Sketch Pen", "Classmate", "Pen", "Multicolor", "Small", "Plastic", 20, "150g", "Drawing");
		a8.getArtMaterialDetails();

		ArtMaterial a9 = new ArtMaterial("Color Pencil", "Camlin", "Pencil", "Multicolor", "Small", "Wood", 12, "100g", "Drawing", 100);
		a9.getArtMaterialDetails();

		ArtMaterial a10 = new ArtMaterial("Canvas", 5, 500);
		a10.getArtMaterialDetails();

		ArtMaterial a11 = new ArtMaterial("Acrylic Paint", "Camel", 10, 300);
		a11.getArtMaterialDetails();

		ArtMaterial a12 = new ArtMaterial("Marker", "Pen", "Black", 5, 150);
		a12.getArtMaterialDetails();
	}
}