class BabyPillow{
		static int netQuantity;
		static String pillowCoverFabric;
		static String pillowFabric;
		static String primaryColor;
		static String secondaryColor;
		static String type;
		static String printOrPatternType;
		static String countryOfOrigin;
    public static void main(String pillow[]) {
        netQuantity = 1;
        pillowCoverFabric = "Cotton";
        pillowFabric = "Cotton";
        primaryColor = "Red";
        secondaryColor = "Red";
        type = "Baby Pillow";
        printOrPatternType = "Printed";
        countryOfOrigin = "India";
        System.out.println("Net Quantity is " + netQuantity);
        System.out.println("Pillow Cover Fabric is " + pillowCoverFabric);
        System.out.println("Pillow Fabric is " + pillowFabric);
        System.out.println("Primary Color is " + primaryColor);
        System.out.println("Secondary Color is " + secondaryColor);
        System.out.println("Type is " + type);
        System.out.println("Print Or Pattern Type is " + printOrPatternType);
        System.out.println("Country of Origin is " + countryOfOrigin);
    }
}