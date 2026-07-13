class Kadai{
    public static String getBrand() {
        return "VAYA";
    }
    public static String getMaterial() {
        return "Cast Iron";
    }
    public static String getSpecialFeature() {
        return "Ergonomic Handle, Gas Stovetop Compatible, Induction Stovetop Compatible, Non Stick, Oven Safe";
    }
    public static String getColour() {
        return "Black";
    }
    public static int getCapacity() {
        return 2300;
    }
    public static String getCompatibleDevices() {
        return "Gas, Smooth Surface Induction, Smooth Surface Non Induction";
    }
    public static String getProductCareInstructions() {
        return "Hand Wash Only, Oven Safe";
    }
    public static int getMaximumTemperature() {
        return 260;
    }
    public static String getHandleMaterial() {
        return "Cast Iron";
    }
    public static double getItemWeight() {
        return 2.65;
    }
    public static String getCountryOfOrigin() {
        return "India";
    }
    public static String getModelName() {
        return "Cast Iron Kadai - 24cm";
    }
    public static String getRecommendedUses() {
        return "Frying, Pan Roasting, Sauteing, Searing, Stir Frying";
    }
    public static String getSpecificUses() {
        return "Kadai";
    }
    public static int getManufactureYear() {
        return 2025;
    }
    public static String getWarrantyDescription() {
        return "1 Year";
    }
    public static String getModelNumber() {
        return "FK00024FE01";
    }
    public static double getCustomerRating() {
        return 4.2;
    }
    public static int getCustomerReviews() {
        return 30;
    }

    public static void main(String ka[]) {

        System.out.println("Features of Kadai:");

        String brand = getBrand();
        System.out.println("Brand is " + brand);

        String material = getMaterial();
        System.out.println("Material is " + material);

        String specialFeature = getSpecialFeature();
        System.out.println("Special Feature is " + specialFeature);

        String colour = getColour();
        System.out.println("Colour is " + colour);

        int capacity = getCapacity();
        System.out.println("Capacity is " + capacity + " Milliliters");

        String compatibleDevices = getCompatibleDevices();
        System.out.println("Compatible Devices are " + compatibleDevices);

        String productCare = getProductCareInstructions();
        System.out.println("Product Care Instructions are " + productCare);

        int maxTemperature = getMaximumTemperature();
        System.out.println("Maximum Temperature is " + maxTemperature + " °C");

        String handleMaterial = getHandleMaterial();
        System.out.println("Handle Material is " + handleMaterial);

        double itemWeight = getItemWeight();
        System.out.println("Item Weight is " + itemWeight + " Kilograms");

        String country = getCountryOfOrigin();
        System.out.println("Country of Origin is " + country);

        String modelName = getModelName();
        System.out.println("Model Name is " + modelName);

        String recommendedUses = getRecommendedUses();
        System.out.println("Recommended Uses are " + recommendedUses);

        String specificUses = getSpecificUses();
        System.out.println("Specific Use is " + specificUses);

        int year = getManufactureYear();
        System.out.println("Manufacture Year is " + year);

        String warranty = getWarrantyDescription();
        System.out.println("Warranty Description is " + warranty);

        String modelNumber = getModelNumber();
        System.out.println("Model Number is " + modelNumber);

        double rating = getCustomerRating();
        System.out.println("Customer Rating is " + rating + " out of 5 Stars");

        int reviews = getCustomerReviews();
        System.out.println("Customer Reviews are " + reviews);
    }
}