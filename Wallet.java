class Wallet{
		static String material;
		static String color;
		static String pattern;
		static int netQuantity;
		static String cardSlot;
		static String type;
		static int noOfCompartments;
		static String countryOfOrigin;
		static String manufacturer;
		static String importer;
		static String packer;
		static int netWeight;
		static String supplier;
    public static void main(String wallet[]) {
        material = "Faux Leather/Leatherette";
        color = "Brown";
        pattern = "Solid";
        netQuantity = 1;
        cardSlot = "1 - 5 Slots";
        type = "Two Fold";
        noOfCompartments = 2;
        countryOfOrigin = "India";
        manufacturer = "A S ENTERPRISES DELHI";
        importer = "No Information Available";
        packer = "A S ENTERPRISES";
        netWeight = 55;
        supplier = "WALLET CLUB c/o Meesho";
        System.out.println("Material is " + material);
        System.out.println("Color is " + color);
        System.out.println("Pattern is " + pattern);
        System.out.println("Net Quantity is " + netQuantity);
        System.out.println("Card Slot is " + cardSlot);
        System.out.println("Type is " + type);
        System.out.println("Number of Compartments is " + noOfCompartments);
        System.out.println("Country of Origin is " + countryOfOrigin);
        System.out.println("Manufacturer is " + manufacturer);
        System.out.println("Importer is " + importer);
        System.out.println("Packer is " + packer);
        System.out.println("Net Weight is " + netWeight + " g");
        System.out.println("Supplier is " + supplier);
    }
}