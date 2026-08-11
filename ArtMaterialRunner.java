class ArtMaterialRunner{

	public static void main(String art[]){

		ArtMaterial a = new ArtMaterial("Color Pencil", "Camlin", "Pencil", "Multicolor", "Small", "Wood", 12, "100g", "Drawing", 100);
		a.getArtMaterialDetails();

		ArtMaterial a1 = new ArtMaterial("Water Color", "Camel", "Paint", "Multicolor", "Medium", "Liquid", 10, "200g", "Painting", 200);
		a1.getArtMaterialDetails();

		ArtMaterial a2 = new ArtMaterial("Sketch Pen", "Classmate", "Pen", "Multicolor", "Small", "Plastic", 20, "150g", "Drawing", 150);
		a2.getArtMaterialDetails();

	}
}