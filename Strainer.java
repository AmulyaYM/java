class Strainer {

    public static String getMaterial() {
        return "Plastic, Stainless Steel";
    }

    public static String getColour() {
        return "Silver And Red";
    }

    public static String getBrand() {
        return "Generic";
    }

    public static String getStyle() {
        return "Modern";
    }

    public static String getProductDimensions() {
        return "32L x 14W x 5H Centimeters";
    }

    public static String getManufacturer() {
        return "Cooko & Friends";
    }

    public static int getManufactureYear() {
        return 2025;
    }

    public static String getModelNumber() {
        return "Ss-Stariner-1";
    }

    public static String getItemTypeName() {
        return "Strainer";
    }

    public static String getCountryOfOrigin() {
        return "India";
    }

    public static double getUnitCount() {
        return 1.0;
    }

    public static String getIncludedComponents() {
        return "Strainer";
    }

    public static String getPackerContactInformation() {
        return "Cooko & Friends";
    }

    public static int getBestSellersRankHomeKitchen() {
        return 2159;
    }

    public static int getBestSellersRankFoodStrainers() {
        return 10;
    }

    public static String getASIN() {
        return "B0F94MT5L7";
    }

    public static String getItemDimensionsLWH() {
        return "32L x 14W x 5H Centimeters";
    }

    public static int getItemWeight() {
        return 150;
    }

    public static double getMeshOpeningSize() {
        return 0.5;
    }

    public static String getEnclosureMaterial() {
        return "Plastic, Stainless Steel";
    }

    public static boolean getDishwasherSafe() {
        return true;
    }

    public static void main(String str[]) {

        System.out.println("Features of Strainer:");

        String material = getMaterial();
        System.out.println("Material is " + material);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String style = getStyle();
        System.out.println("Style is " + style);

        String productDimensions = getProductDimensions();
        System.out.println("Product Dimensions are " + productDimensions);

        String manufacturer = getManufacturer();
        System.out.println("Manufacturer is " + manufacturer);

        int manufactureYear = getManufactureYear();
        System.out.println("Manufacture Year is " + manufactureYear);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        String itemTypeName = getItemTypeName();
        System.out.println("Item Type Name is " + itemTypeName);

        String countryOfOrigin = getCountryOfOrigin();
        System.out.println("Country of Origin is " + countryOfOrigin);

        double unitCount = getUnitCount();
        System.out.println("Unit Count is " + unitCount + " Piece");

        String includedComponents = getIncludedComponents();
        System.out.println("Included Components are " + includedComponents);

        String packerContactInformation = getPackerContactInformation();
        System.out.println("Packer Contact Information is " + packerContactInformation);

        int bestSellersRankHomeKitchen = getBestSellersRankHomeKitchen();
        System.out.println("Best Sellers Rank in Home & Kitchen is " + bestSellersRankHomeKitchen);

        int bestSellersRankFoodStrainers = getBestSellersRankFoodStrainers();
        System.out.println("Best Sellers Rank in Food Strainers is " + bestSellersRankFoodStrainers);

        String asin = getASIN();
        System.out.println("ASIN is " + asin);

        String itemDimensions = getItemDimensionsLWH();
        System.out.println("Item Dimensions (L x W x H) are " + itemDimensions);

        int itemWeight = getItemWeight();
        System.out.println("Item Weight is " + itemWeight + " Grams");

        double meshOpeningSize = getMeshOpeningSize();
        System.out.println("Mesh Opening Size is " + meshOpeningSize + " Millimeters");

        String enclosureMaterial = getEnclosureMaterial();
        System.out.println("Enclosure Material is " + enclosureMaterial);

        boolean dishwasherSafe = getDishwasherSafe();
        System.out.println("Dishwasher Safe: " + dishwasherSafe);
    }
}