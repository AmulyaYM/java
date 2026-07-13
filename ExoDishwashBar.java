class ExoDishwashBar {
		static String brand;
		static String itemForm;
		static String scent;
		static String specificUsesForProduct;
		static String materialFeature;
		static int itemVolume;
		static double netQuantity;
		static String surfaceRecommendation;
		static String materialTypeFree;
		static String specialFeature;
		static String containsLiquidContents;
		static String cleaningAgentFormulation;
    public static void main(String exo[]) {
        brand = "Exo";
        itemForm = "Bar";
        scent = "Unscented";
        specificUsesForProduct = "Utensil";
        materialFeature = "Biobased";
        itemVolume = 3;
        netQuantity = 360.0;
        surfaceRecommendation = "Cookware";
        materialTypeFree = "Alcohol Free, Harmful Chemical Free";
        specialFeature = "Antibacterial";
        containsLiquidContents = "No";
        cleaningAgentFormulation = "Detergent";
        System.out.println("Brand is " + brand);
        System.out.println("Item Form is " + itemForm);
        System.out.println("Scent is " + scent);
        System.out.println("Specific Uses For Product is " + specificUsesForProduct);
        System.out.println("Material Feature is " + materialFeature);
        System.out.println("Item Volume is " + itemVolume);
        System.out.println("Net Quantity is " + netQuantity + " Grams");
        System.out.println("Surface Recommendation is " + surfaceRecommendation);
        System.out.println("Material Type Free is " + materialTypeFree);
        System.out.println("Special Feature is " + specialFeature);
        System.out.println("Contains Liquid Contents? " + containsLiquidContents);
        System.out.println("Cleaning Agent Formulation is " + cleaningAgentFormulation);
    }
}