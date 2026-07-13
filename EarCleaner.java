class EarCleaner{
		static String material;
		static String type;
		static int netQuantity;
		static String powerSource;
		static int productLength;
		static int productHeight;
		static int productWidth;
		static String genericName;
		static String productDimensionUnit;
		static String chargeable;
		static String warrantyPeriod;
		static String countryOfOrigin;
    public static void main(String ear[]) {
        material = "ABS Plastic";
        type = "Manual";
        netQuantity = 1;
        powerSource = "Rechargeable Batteries";
        productLength = 1;
        productHeight = 1;
        productWidth = 1;
        genericName = "Ear Cleaner";
        productDimensionUnit = "cm";
        chargeable = "No";
        warrantyPeriod = "12 Months";
        countryOfOrigin = "India";
        System.out.println("Material is " + material);
        System.out.println("Type is " + type);
        System.out.println("Net Quantity is " + netQuantity);
        System.out.println("Power Source is " + powerSource);
        System.out.println("Product Length is " + productLength);
        System.out.println("Product Height is " + productHeight);
        System.out.println("Product Width is " + productWidth);
        System.out.println("Generic Name is " + genericName);
        System.out.println("Product Dimension Unit is " + productDimensionUnit);
        System.out.println("Chargeable is " + chargeable);
        System.out.println("Warranty Period is " + warrantyPeriod);
        System.out.println("Country of Origin is " + countryOfOrigin);
    }
}